<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\CategoryController;
use App\Http\Controllers\UserController;
use App\Http\Controllers\MemberProfileController;
<<<<<<< HEAD
use App\Http\Middleware\CheckMemberAccess;
=======
// use App\Http\Middleware\CheckMemberAccess; // Sudah dinonaktifkan
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
use App\Http\Controllers\BookController;
use App\Http\Controllers\LoanController;
use App\Http\Controllers\AuthorController;
use App\Http\Middleware\CheckIdNumeric;
<<<<<<< HEAD

Route::middleware([CheckMemberAccess::class])->group(function () {
    Route::get('/member-profiles', [MemberProfileController::class, 'index']);
    Route::get('/member-profiles/{id}', [MemberProfileController::class, 'show']);
    Route::post('/member-profiles', [MemberProfileController::class, 'store']);
});

Route::prefix('users')->group(function () {
    Route::get('/', [UserController::class, 'index']);
    Route::get('/{id}', [UserController::class, 'show']);
    Route::post('/', [UserController::class, 'store']);
});

Route::get('/user', function (Request $request) {
    return $request->user();
})->middleware('auth:sanctum');

Route::prefix('categories')->group(function () {
    Route::post('/', [CategoryController::class, 'create'])->middleware('validate.category');
    Route::get('/', [CategoryController::class, 'getAll']);
    Route::get('/{id}', [CategoryController::class, 'getOne']);
});

Route::prefix('books')->group(function () {
    Route::get('/', [BookController::class, 'index']);
    Route::get('/{id}', [BookController::class, 'show']);
    Route::post('/', [BookController::class, 'store'])->middleware('validate.book');
    Route::put('/{id}', [BookController::class, 'update'])->middleware('validate.book');
    Route::delete('/{id}', [BookController::class, 'destroy']);
});

Route::middleware([CheckMemberAccess::class, 'check.role'])->prefix('loans')->group(function () {
    Route::get('/', [LoanController::class, 'index']);       
    Route::get('/{id}', [LoanController::class, 'show']);    
    Route::post('/', [LoanController::class, 'store']);      
    Route::put('/{id}', [LoanController::class, 'update']);  
    Route::delete('/{id}', [LoanController::class, 'destroy']);
});

Route::middleware([CheckIdNumeric::class])->group(function () {
    Route::get('/authors', [AuthorController::class, 'index']);
    Route::post('/authors', [AuthorController::class, 'store']);
    Route::post('/authors/{id}/attach', [AuthorController::class, 'attachBook']);
=======
use App\Http\Controllers\AuthController;

// --- ROUTE AUTHENTICATION (Tidak perlu token) ---
Route::prefix('auth')->group(function () {
    Route::post('/register', [AuthController::class, 'register']);
    Route::post('/login', [AuthController::class, 'login']);
});

// --- SEMUA ROUTE UTP DIBUNGKUS AUTH:API (Wajib pakai token JWT) ---
Route::middleware(['auth:api'])->group(function () {
    
    // Route Auth Khusus Login
    Route::post('/auth/logout', [AuthController::class, 'logout']);
    Route::get('/auth/profile', [AuthController::class, 'getUserProfile']);

    // Route Modul User (Ferry)
    Route::prefix('users')->group(function () {
        Route::get('/', [UserController::class, 'index']);
        Route::get('/{id}', [UserController::class, 'show']);
        Route::post('/', [UserController::class, 'store']);
        Route::put('/{id}', [UserController::class, 'update']);
        Route::delete('/{id}', [UserController::class, 'destroy'])->middleware('check.role:admin');
    });

    // Route Modul Member Profile (Angel)
    Route::prefix('member-profiles')->group(function () {
        Route::get('/', [MemberProfileController::class, 'index']);
        Route::get('/{id}', [MemberProfileController::class, 'show']);
        Route::post('/', [MemberProfileController::class, 'store']);
        Route::put('/{id}', [MemberProfileController::class, 'update']);
        Route::delete('/{id}', [MemberProfileController::class, 'destroy'])->middleware('check.role:admin');
    });

    // Route Modul Category (Haidar)
    Route::prefix('categories')->group(function () {
        Route::get('/', [CategoryController::class, 'getAll']);
        Route::get('/{id}', [CategoryController::class, 'getOne']);
        Route::post('/', [CategoryController::class, 'create'])->middleware('validate.category');
    });

    // Route Modul Book (Nadhira)
    Route::prefix('books')->group(function () {
        Route::get('/', [BookController::class, 'index']);
        Route::get('/{id}', [BookController::class, 'show']);
        Route::post('/', [BookController::class, 'store'])->middleware('validate.book');
        Route::put('/{id}', [BookController::class, 'update'])->middleware('validate.book');
        Route::delete('/{id}', [BookController::class, 'destroy'])->middleware('check.role:admin'); // Hanya Admin
    });

    // Route Modul Loan (Zanita)
    // CheckMemberAccess DIHAPUS agar Admin bisa akses
    Route::prefix('loans')->group(function () {
        Route::get('/', [LoanController::class, 'index']);       
        Route::get('/{id}', [LoanController::class, 'show']);    
        Route::post('/', [LoanController::class, 'store']);      
        Route::put('/{id}', [LoanController::class, 'update']);  
        Route::delete('/{id}', [LoanController::class, 'destroy'])->middleware('check.role:admin'); // Hanya Admin
    });

    // Route Modul Author & Tags (Naufaldi - KAMU)
    Route::middleware([CheckIdNumeric::class])->group(function () {
        Route::get('/authors', [AuthorController::class, 'index']);
        Route::get('/authors/{id}', [AuthorController::class, 'show']);
        Route::post('/authors', [AuthorController::class, 'store']);
        Route::put('/authors/{id}', [AuthorController::class, 'update']);
        Route::post('/authors/{id}/attach', [AuthorController::class, 'attachBook']);
        Route::delete('/authors/{id}', [AuthorController::class, 'destroy'])->middleware('check.role:admin'); // Hanya Admin
    });

>>>>>>> 2346ec8 (feat: complete full UAP project structure)
});