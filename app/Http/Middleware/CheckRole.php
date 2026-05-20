<?php

namespace App\Http\Middleware;

use Closure;
use Illuminate\Http\Request;

class CheckRole
{
    public function handle(Request $request, Closure $next)
    {
        // ambil header Role dari request
        $role = $request->header('Role');

        // cek apakah role admin
        if ($role !== 'admin') {
            return response()->json([
                'message' => 'Akses ditolak! Hanya admin.'
            ], 403);
        }

        return $next($request);
    }
}
