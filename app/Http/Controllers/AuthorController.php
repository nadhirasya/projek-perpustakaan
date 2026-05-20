<?php

namespace App\Http\Controllers;

<<<<<<< HEAD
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
=======
use Illuminate\Http\Request;
use App\Models\Author;

class AuthorController extends Controller
{
    public function index()
    {
        $authors = Author::all();
        return response()->json(['data' => $authors], 200);
    }

    public function show($id)
    {
        $author = Author::with('books')->find($id);
        
        if (!$author) {
            return response()->json(['message' => 'Penulis tidak ditemukan'], 404);
        }
        
        return response()->json(['data' => $author], 200);
    }

    public function store(Request $request)
    {
        $request->validate([
            'name' => 'required|string|max:255',
            'bio' => 'nullable|string',
        ]);

        $author = Author::create($request->all());

        return response()->json(['message' => 'Penulis berhasil ditambahkan', 'data' => $author], 201);
    }

    public function update(Request $request, $id)
    {
        $author = Author::find($id);

        if (!$author) {
            return response()->json(['message' => 'Penulis tidak ditemukan'], 404);
        }

        $request->validate([
            'name' => 'sometimes|required|string|max:255',
            'bio' => 'nullable|string',
        ]);

        $author->update($request->all());

        return response()->json(['message' => 'Penulis berhasil diupdate', 'data' => $author], 200);
    }

    public function destroy($id)
    {
        $author = Author::find($id);

        if (!$author) {
            return response()->json(['message' => 'Penulis tidak ditemukan'], 404);
        }

        // Endpoint ini sudah diproteksi middleware 'check.role:admin' di routes/api.php
        $author->delete();

        return response()->json(['message' => 'Penulis berhasil dihapus'], 200);
    }

    // Fungsi tambahan untuk mengaitkan Penulis dengan Buku (Relasi Many-to-Many)
    public function attachBook(Request $request, $id)
    {
        $author = Author::find($id);

        if (!$author) {
            return response()->json(['message' => 'Penulis tidak ditemukan'], 404);
        }

        $request->validate([
            'book_id' => 'required|exists:books,id'
        ]);

        // Menyambungkan data di tabel pivot author_book
        $author->books()->syncWithoutDetaching([$request->book_id]);

        return response()->json(['message' => 'Buku berhasil dikaitkan dengan penulis'], 200);
    }
}
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
