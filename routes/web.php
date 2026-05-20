<?php

use Illuminate\Support\Facades\Route;

<<<<<<< HEAD
Route::get('/', function () {
    return view('welcome');
});
=======
Route::get('/{any}', function () {
    return view('welcome');
})->where('any', '.*');
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
