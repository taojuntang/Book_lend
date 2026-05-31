export const userRoutes = [
  { path: 'home', component: () => import('../views/user/Home.vue') },
  { path: 'search', component: () => import('../views/user/BookSearch.vue') },
  { path: 'borrow', component: () => import('../views/user/BorrowHistory.vue') },
  { path: 'borrow/:id', component: () => import('../views/user/BorrowDetail.vue') },
  { path: 'profile', component: () => import('../views/user/Profile.vue') }
]