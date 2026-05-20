import './bootstrap';
import { createApp } from 'vue';

import App from '../../frontend/src/App.vue'; 

import router from '../../frontend/src/router/index.js'; 

const app = createApp(App);

app.use(router);
app.mount('#app');