<?php

namespace App\Http\Middleware;

use Closure;
use Illuminate\Http\Request;
use Symfony\Component\HttpFoundation\Response;

class CheckAdminRole
{
    public function handle(Request $request, Closure $next): Response
    {
        // Logika dummy sederhana: Mengecek header 'Role-Pengguna'
        // Dalam aplikasi nyata, ini biasanya menggunakan autentikasi token seperti Laravel Sanctum (auth()->user()->role)
        $role = $request->header('Role-Pengguna');

        if ($role !== 'admin') {
            return response()->json([
                'message' => 'Akses ditolak. Hanya pustakawan (admin) yang diizinkan.'
            ], 403);
        }

        return $next($request);
    }
}