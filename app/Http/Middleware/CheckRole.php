<?php

namespace App\Http\Middleware;

use Closure;
use Illuminate\Http\Request;

class CheckRole
{
    public function handle(Request $request, Closure $next)
    {
        // Ambil user dari token JWT
        $user = auth('api')->user();

        // Cek apakah user ada dan rolenya admin
        if (!$user || $user->role !== 'admin') {
            return response()->json([
                'message' => 'Akses ditolak! Hanya admin.'
            ], 403);
        }

        return $next($request);
    }
}