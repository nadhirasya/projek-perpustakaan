import { createRouter, createWebHistory } from 'vue-router'

// Komponen Utama
import LoginView from '../components/LoginView.vue' // Tetap mengarah ke components punya temanmu
import RegisterView from '../views/RegisterView.vue'
import DashboardView from '../views/DashboardView.vue'

// Modul Member Profiles (Kerjaan Angel)
import MemberProfilesView from '../views/member-profiles/MemberProfilesView.vue'
import AddMemberProfileView from '../views/member-profiles/AddMemberProfileView.vue'
import EditMemberProfileView from '../views/member-profiles/EditMemberProfileView.vue'
import DetailMemberProfileView from '../views/member-profiles/DetailMemberProfileView.vue'

// Modul Authors (Kerjaanmu - PATH SUDAH DIBENARKAN & DIBUKA KOMENNYA)
import AuthorsView from '../views/authors/AuthorsView.vue'
import AddAuthorView from '../views/authors/AddAuthorView.vue'
import EditAuthorView from '../views/authors/EditAuthorView.vue'
import DetailAuthorView from '../views/authors/DetailAuthorView.vue'

// Modul Categories 
import CategoriesView from '../views/categories/CategoriesView.vue'
import AddCategoryView from '../views/categories/AddCategoryView.vue'
import EditCategoryView from '../views/categories/EditCategoryView.vue'
import DetailCategoryView from '../views/categories/DetailCategoryView.vue'

// Modul Books
import BooksView from '../views/books/BooksView.vue'
import AddBookView from '../views/books/AddBookView.vue'
import EditBookView from '../views/books/EditBookView.vue'
import DetailBookView from '../views/books/DetailBookView.vue'

// Modul Loans
import LoansView from '../views/loans/LoansView.vue'
import AddLoanView from '../views/loans/AddLoanView.vue'
import EditLoanView from '../views/loans/EditLoanView.vue'
import DetailLoanView from '../views/loans/DetailLoanView.vue'

// Modul Users
import UsersView from '../views/users/UsersView.vue'
import AddUserView from '../views/users/AddUserView.vue'
import EditUserView from '../views/users/EditUserView.vue'
import DetailUserView from '../views/users/DetailUserView.vue'

const routes = [
  { path: '/', redirect: '/login' },
  { path: '/login', name: 'login', component: LoginView },
  { path: '/register', name: 'register', component: RegisterView },
  { path: '/dashboard', name: 'dashboard', component: DashboardView, meta: { requiresAuth: true } },

  // --- ROUTE MEMBER PROFILES ---
  { path: '/member-profiles', component: MemberProfilesView, meta: { requiresAuth: true } },
  { path: '/member-profiles/add', component: AddMemberProfileView, meta: { requiresAuth: true } },
  { path: '/member-profiles/:id', component: DetailMemberProfileView, meta: { requiresAuth: true } },
  { path: '/member-profiles/edit/:id', component: EditMemberProfileView, meta: { requiresAuth: true } },

  // --- ROUTE AUTHORS (TUGASMU) ---
  { path: '/authors', component: AuthorsView, meta: { requiresAuth: true } },
  { path: '/authors/add', component: AddAuthorView, meta: { requiresAuth: true } },
  { path: '/authors/:id', component: DetailAuthorView, meta: { requiresAuth: true } },
  { path: '/authors/edit/:id', component: EditAuthorView, meta: { requiresAuth: true } },

  // --- ROUTE CATEGORIES ---
  { path: '/categories', component: CategoriesView, meta: { requiresAuth: true } },
  { path: '/categories/add', component: AddCategoryView, meta: { requiresAuth: true } },
  { path: '/categories/:id', component: DetailCategoryView, meta: { requiresAuth: true } },
  { path: '/categories/edit/:id', component: EditCategoryView, meta: { requiresAuth: true } },

  // --- ROUTE BOOKS ---
  { path: '/books', component: BooksView, meta: { requiresAuth: true } },
  { path: '/books/add', component: AddBookView, meta: { requiresAuth: true } },
  { path: '/books/:id', component: DetailBookView, meta: { requiresAuth: true } },
  { path: '/books/edit/:id', component: EditBookView, meta: { requiresAuth: true } },

  // --- ROUTE LOANS ---
  { path: '/loans', component: LoansView, meta: { requiresAuth: true } },
  { path: '/loans/add', component: AddLoanView, meta: { requiresAuth: true } },
  { path: '/loans/:id', component: DetailLoanView, meta: { requiresAuth: true } },
  { path: '/loans/edit/:id', component: EditLoanView, meta: { requiresAuth: true } },

  // --- ROUTE USERS ---
  { path: '/users', component: UsersView, meta: { requiresAuth: true } },
  { path: '/users/add', component: AddUserView, meta: { requiresAuth: true } },
  { path: '/users/:id', component: DetailUserView, meta: { requiresAuth: true } },
  { path: '/users/edit/:id', component: EditUserView, meta: { requiresAuth: true } },
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.meta.requiresAuth && !token) {
    next('/login')
  } else {
    next()
  }
})

export default router