// pages/owner-register/owner-register.js 老板注册页
const api = require('../../utils/api.js');

Page({
  data: {
    username: '',
    password: '',
    confirmPassword: '',
    error: '',
    loading: false
  },

  onUsernameInput(e) {
    this.setData({ username: e.detail.value, error: '' });
  },

  onPasswordInput(e) {
    this.setData({ password: e.detail.value, error: '' });
  },

  onConfirmInput(e) {
    this.setData({ confirmPassword: e.detail.value, error: '' });
  },

  onRegister() {
    if (this.data.loading) return;

    const username = this.data.username.trim();
    const password = this.data.password;
    const confirmPassword = this.data.confirmPassword;

    if (!/^[A-Za-z0-9_]{3,32}$/.test(username)) {
      this.setData({ error: '用户名只能是 3-32 位字母、数字或下划线' });
      return;
    }
    if (password.length < 6 || password.length > 32) {
      this.setData({ error: '密码长度必须是 6-32 位' });
      return;
    }
    if (password !== confirmPassword) {
      this.setData({ error: '两次输入的密码不一致' });
      return;
    }

    this.setData({ loading: true, error: '' });
    api.ownerRegister(username, password)
      .then(() => {
        wx.showToast({ title: '注册成功，请登录', icon: 'success' });
        setTimeout(() => wx.navigateBack(), 800);
      })
      .catch(err => {
        this.setData({ error: err.message || '注册失败' });
      })
      .then(() => this.setData({ loading: false }));
  },

  onCancel() {
    wx.navigateBack();
  }
});
