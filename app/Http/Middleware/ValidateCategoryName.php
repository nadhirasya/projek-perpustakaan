<?php

namespace App\Http\Middleware;

use Closure;
use Illuminate\Http\Request;
use Symfony\Component\HttpFoundation\Response;

class ValidateCategoryName
{
    public function handle(Request $request, Closure $next): Response
    {
        if (empty($request->name)) {
            return response()->json([
                'success' => false,
                'message' => 'Nama kategori buku tidak boleh kosong!'
            ], 400);
        }

        return $next($request);
    }
}