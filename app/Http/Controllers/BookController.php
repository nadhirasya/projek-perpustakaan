<?php

namespace App\Http\Controllers;

use App\Models\Book;
use Illuminate\Http\Request;

class BookController extends Controller
{
    public function index() {
    $books = \App\Models\Book::with(['category', 'author'])->get();
    return response()->json(['data' => $books]); 
}

    public function show($id)
    {
        $book = Book::with('category')->find($id);
        
        if (!$book) {
            return response()->json(['message' => 'Buku tidak ditemukan'], 404);
        }
        return response()->json(['data' => $book], 200);
    }

    public function store(Request $request)
    {
        // Validasi sudah ditangani oleh middleware 'validate.book' di routes
        $book = Book::create($request->all());
        return response()->json(['message' => 'Buku berhasil ditambahkan', 'data' => $book], 201);
    }

public function update(Request $request, $id) {
    $book = \App\Models\Book::findOrFail($id);
    $book->update($request->all());
    return response()->json(['message' => 'Data berhasil diupdate']);
}

    public function destroy($id)
    {
        $book = Book::find($id);
        
        if (!$book) {
            return response()->json(['message' => 'Buku tidak ditemukan'], 404);
        }

        $book->delete();
        return response()->json(['message' => 'Buku berhasil dihapus'], 200);
    }
}