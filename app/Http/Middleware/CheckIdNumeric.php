<?php

namespace App\Http\Middleware;

use Closure;
use Illuminate\Http\Request;
use Symfony\Component\HttpFoundation\Response;

class CheckIdNumeric
{
    /**
     * Handle an incoming request.
     *
     * @param  Closure(Request): (Response)  $next
     */
    public function handle($request, Closure $next) {
    if ($request->route('id') && !is_numeric($request->route('id'))) {
        return response()->json(['message' => 'Parameter ID harus berupa angka!'], 400);
    }
    return $next($request);
}
}