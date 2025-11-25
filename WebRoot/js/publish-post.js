/**
 * Created by zjianhao on 16-3-26.
 */

function onselected(obj){

    var mainForum = document.getElementById("mainforum");
    console.log("size:"+mainForum.length);
    for (var i =0; i<mainForum.length; i++){
        console.log("main:"+mainForum[i].value);
        var sub = document.getElementById(mainForum[i].value);
        sub.style.display = "none";
        sub.name="sub"
        console.log("sub value:"+sub.value);
    }
    var value = obj.value;
    console.log("select value:"+value);
    var subForum = document.getElementById(value);
    subForum.style.display = "";
    subForum.name = "subForum"

}

// 自动保存草稿的时间间隔（毫秒）
var AUTO_SAVE_INTERVAL = 30000; // 30秒
// 上次保存的时间
var lastSaveTime = 0;
// 保存草稿的定时器
var saveDraftTimer;

// 初始化自动保存
function initAutoSave() {
    // 检查是否有帖子ID（编辑模式）
    var postId = getPostId();
    if (postId > 0) {
        // 启动自动保存定时器
        saveDraftTimer = setInterval(autoSaveDraft, AUTO_SAVE_INTERVAL);
    }
}

// 获取帖子ID
function getPostId() {
    var postId = 0;
    var urlParams = new URLSearchParams(window.location.search);
    if (urlParams.has('postId')) {
        postId = parseInt(urlParams.get('postId'));
    }
    return postId;
}

// 自动保存草稿
function autoSaveDraft() {
    var now = Date.now();
    // 检查是否需要保存（避免过于频繁）
    if (now - lastSaveTime < AUTO_SAVE_INTERVAL) {
        return;
    }
    
    var postId = getPostId();
    var title = document.getElementById('textfile').value;
    var content = CKEDITOR.instances.ckeditor.getData();
    
    // 检查内容是否有变化
    if (title.trim() === '' && content.trim() === '') {
        return;
    }
    
    saveDraft(postId, title, content, '自动保存');
    lastSaveTime = now;
}

// 手动保存草稿
function manualSaveDraft() {
    var postId = getPostId();
    var title = document.getElementById('textfile').value;
    var content = CKEDITOR.instances.ckeditor.getData();
    
    if (title.trim() === '' && content.trim() === '') {
        alert('请输入帖子标题或内容');
        return;
    }
    
    saveDraft(postId, title, content, '手动保存');
}

// 保存草稿到服务器
function saveDraft(postId, title, content, versionDesc) {
    // 使用AJAX保存草稿
    var xhr = new XMLHttpRequest();
    xhr.open('POST', 'saveDraft.action', true);
    xhr.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
    xhr.onreadystatechange = function() {
        if (xhr.readyState === 4 && xhr.status === 200) {
            var response = JSON.parse(xhr.responseText);
            if (response.success) {
                console.log('草稿保存成功');
                // 可以添加保存成功的提示
            } else {
                console.error('草稿保存失败: ' + response.message);
            }
        }
    };
    
    var params = 'postId=' + postId + '&title=' + encodeURIComponent(title) + '&content=' + encodeURIComponent(content) + '&versionDesc=' + encodeURIComponent(versionDesc);
    xhr.send(params);
}

// 页面加载完成后初始化
window.onload = function() {
    initAutoSave();
};