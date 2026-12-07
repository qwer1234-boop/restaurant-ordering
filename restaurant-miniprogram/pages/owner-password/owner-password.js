// pages/owner-password/owner-password.js 修改老板密码
const api = require('../../utils/api.js');
const app = getApp();

Page({
  data: {
    oldPassword: '',
    newPassword: '',
    confirmPassword: '',
    error: '',
    loading: false
  },

  onOldInput(e) {
    this.setData({ oldPassword: e.detail.value, error: '' });
  },

  onNewInput(e) {
    this.setData({ newPassword: e.detail.value, error: '' });
  },

  onConfirmInput(e) {
    this.setData({ confirmPassword: e.detail.value, error: '' });
  },

  onSave() {
    if (this.data.loading) return;

    const oldPassword = this.data.oldPassword;
    const newPassword = this.data.newPassword;
    const confirmPassword = this.data.confirmPassword;

    if (!oldPassword) {
      this.setData({ error: '请输入旧密码' });
      return;
    }
    if (newPassword.length < 6 || newPassword.length > 32) {
      this.setData({ error: '新密码长度必须是 6-32 位' });
      return;
    }
    if (newPassword !== confirmPassword) {
      this.setData({ error: '两次输入的新密码不一致' });
      return;
    }
    if (oldPassword === newPassword) {
      this.setData({ error: '新密码不能和旧密码相同' });
      return;
    }

    this.setData({ loading: true, error: '' });
    api.ownerChangePassword(oldPassword, newPassword)
      .then(() => {
        wx.showToast({ title: '修改成功，请重新登录', icon: 'success' });
        app.clearOwnerSession();
        setTimeout(() => wx.reLaunch({ url: '/pages/owner-login/owner-login' }), 900);
      })
      .catch(err => {
        this.setData({ error: err.message || '修改失败' });
      })
      .then(() => this.setData({ loading: false }));
  },

  onCancel() {
    wx.navigateBack();
  }
});
