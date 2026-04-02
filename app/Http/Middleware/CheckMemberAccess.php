<?php

namespace App\Http\Middleware;

use Closure;
use Illuminate\Http\Request;
use Symfony\Component\HttpFoundation\Response;

class CheckMemberAccess
{
    public function handle(Request $request, Closure $next): Response
    {
        if (!$request->hasHeader('Kelompok-1')) {
            return response()->json(['message' => 'Akses ditolak! Header Kelompok-1 hilang.'], 401);
        }
        return $next($request);
    }
}