<?php

namespace App\Http\Controllers;

use App\Models\Author;
use Illuminate\Http\Request;

class AuthorController extends Controller
{
    public function index() {
    return response()->json(Author::with('books')->get());
}

public function store(Request $request) {
    $author = Author::create($request->all());
    return response()->json($author, 201);
}

public function attachBook(Request $request, $id) {
    $author = Author::findOrFail($id);
    $author->books()->attach($request->book_id);
    return response()->json(['message' => 'Buku berhasil dihubungkan ke penulis']);
}
}
