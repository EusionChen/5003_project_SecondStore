<template>
    <div class="header">
        <!-- 给router-link添加内容，确保点击区域，同时用类名绑定样式 -->
        <router-link to="/" class="logo"></router-link>
        <div class="search">
            <HeaderSearch/>
            <HeaderCategory/>
        </div>
        <HeaderCart/>
    </div>
</template>

<script>
import HeaderCart from './HeaderCart.vue'
import HeaderCategory from './HeaderCategory.vue'
import HeaderSearch from './HeaderSearch.vue'
export default {
    name: 'Header',
    components: {
        HeaderCart,
        HeaderSearch,
        HeaderCategory
    },
}
</script>

<style scoped>
/* 全局样式建议移到App.vue的全局style，避免组件内重复 */
/* 这里保留组件内必要样式，优先用flex布局替代float */
.header {
    /* 用flex实现水平居中+均匀分布，适配所有屏幕 */
    display: flex;
    align-items: center; /* 子元素垂直居中 */
    justify-content: center; /* 整体水平居中 */
    gap: 60px; /* 替代margin-right，控制子元素间距 */
    margin: 35px auto;
    height: 88px;
    width: 80%; /* 限制最大宽度，避免过宽 */
    max-width: 1500px; /* 固定最大宽度，适配大屏 */
    overflow: hidden;
}

/* logo样式单独提取，配置完整的背景图属性 */
.logo {
    display: inline-block; /* 确保宽高生效 */
    width: 288px;
    height: 88px; /* 与Header高度一致，避免logo被截断 */
    text-decoration: none;
    /* 完整背景图配置：路径 + 不重复 + 居中 + 适配容器 */
    background: url(../assets/logo.jpg) no-repeat center center;
    background-size: contain; /* 保持图片比例，完全适配容器 */
}

.header .search {
    width: 500px;
    height: 88px;
    /* 去掉float，flex子元素自动横向排列 */
}

/* 若HeaderCart有浮动，也去掉，用flex自然排列 */
</style>