<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\CategoryController;
use App\Http\Controllers\UserController;
use App\Http\Controllers\MemberProfileController;
use App\Http\Middleware\CheckMemberAccess;
use App\Http\Controllers\BookController;
use App\Http\Controllers\LoanController;
use App\Http\Controllers\AuthorController;
use App\Http\Middleware\CheckIdNumeric;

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
});