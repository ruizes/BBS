// 自动保存草稿功能
(function() {
    // 自动保存间隔（毫秒），默认5分钟
    var AUTO_SAVE_INTERVAL = 5 * 60 * 1000;
    // 上次保存时间
    var lastSaveTime = 0;
    // 保存状态标志
    var isSaving = false;
    // 提示元素
    var saveTip = null;
    
    // 初始化自动保存
    function initAutoSave() {
        // 检查是否在编辑页面
        if (window.location.pathname.indexOf('publish_post.jsp') === -1) {
            return;
        }
        
        // 创建保存提示元素
        createSaveTip();
        
        // 定时自动保存
        setInterval(autoSave, AUTO_SAVE_INTERVAL);
        
        // 页面关闭前提示保存
        window.addEventListener('beforeunload', function(e) {
            var content = CKEDITOR.instances.ckeditor.getData();
            var title = document.getElementById('textfile').value;
            
            if (title.trim() !== '' || content.trim() !== '') {
                e.preventDefault();
                e.returnValue = '您的帖子内容尚未保存，确定要离开吗？';
            }
        });
    }
    
    // 创建保存提示元素
    function createSaveTip() {
        saveTip = document.createElement('div');
        saveTip.style.cssText = `
            position: fixed;
            top: 20px;
            right: 20px;
            padding: 10px 20px;
            border-radius: 4px;
            color: white;
            font-weight: bold;
            z-index: 9999;
            opacity: 0;
            transition: opacity 0.3s;
        `;
        document.body.appendChild(saveTip);
    }
    
    // 显示保存提示
    function showSaveTip(message, type) {
        if (!saveTip) return;
        
        saveTip.textContent = message;
        saveTip.style.backgroundColor = type === 'success' ? '#4CAF50' : '#f44336';
        saveTip.style.opacity = '1';
        
        // 3秒后隐藏提示
        setTimeout(function() {
            saveTip.style.opacity = '0';
        }, 3000);
    }
    
    // 自动保存函数
    function autoSave() {
        // 检查是否正在保存
        if (isSaving) return;
        
        // 获取帖子ID
        var postId = <%= post != null ? post.getId() : 0 %>;
        // 如果是新帖子，不自动保存
        if (postId === 0) return;
        
        // 获取编辑器内容
        var content = CKEDITOR.instances.ckeditor.getData();
        // 获取标题
        var title = document.getElementById('textfile').value;
        
        // 如果内容为空，不保存
        if (title.trim() === '' && content.trim() === '') return;
        
        // 检查是否需要保存（内容有变化或超过保存间隔）
        var now = Date.now();
        if (now - lastSaveTime < AUTO_SAVE_INTERVAL) return;
        
        // 标记为正在保存
        isSaving = true;
        showSaveTip('正在自动保存草稿...', 'success');
        
        // 创建表单并提交
        var form = document.createElement('form');
        form.method = 'post';
        form.action = '<%= path %>/savedraft.action';
        
        var titleInput = document.createElement('input');
        titleInput.type = 'hidden';
        titleInput.name = 'title';
        titleInput.value = title;
        form.appendChild(titleInput);
        
        var contentInput = document.createElement('input');
        contentInput.type = 'hidden';
        contentInput.name = 'content';
        contentInput.value = content;
        form.appendChild(contentInput);
        
        var postIdInput = document.createElement('input');
        postIdInput.type = 'hidden';
        postIdInput.name = 'postId';
        postIdInput.value = postId;
        form.appendChild(postIdInput);
        
        // 监听表单提交完成
        form.addEventListener('load', function() {
            isSaving = false;
            lastSaveTime = now;
            showSaveTip('草稿已自动保存', 'success');
        });
        
        form.addEventListener('error', function() {
            isSaving = false;
            showSaveTip('自动保存失败', 'error');
        });
        
        // 提交表单
        document.body.appendChild(form);
        form.submit();
    }
    
    // 页面加载完成后初始化自动保存
    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', initAutoSave);
    } else {
        initAutoSave();
    }
})();