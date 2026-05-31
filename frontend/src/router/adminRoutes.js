export const adminRoutes = [
  { path: 'dashboard', component: () => import('../views/admin/Dashboard.vue') },
  { path: 'books', component: () => import('../views/admin/BookManagement.vue') },
  { path: 'users', component: () => import('../views/admin/UserManagement.vue') },
  { path: 'borrows', component: () => import('../views/admin/BorrowManagement.vue') },
  { path: 'notifications', component: () => import('../views/admin/NotificationCenter.vue') }
]