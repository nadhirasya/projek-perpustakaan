<?php

namespace App\Http\Controllers;

use App\Models\Book;
use Illuminate\Http\Request;

class BookController extends Controller
{
<<<<<<< HEAD
    /**
     * Tampilkan semua buku beserta kategori
     */
    public function index()
    {
        $books = Book::with('category')->get();
        return response()->json($books);
    }

    /**
     * Tampilkan satu buku berdasarkan ID beserta kategori
     */
    public function show($id)
    {
        $book = Book::with('category')->findOrFail($id);
        return response()->json($book);
    }

    /**
     * Tambah buku baru
     */
    public function store(Request $request)
    {
        $request->validate([
            'title' => 'required|string',
            'author' => 'required|string',
            'description' => 'nullable|string',
            'category_id' => 'required|exists:categories,id',
        ]);

        $book = Book::create($request->all());
        $book->load('category');

        return response()->json([
            'message' => 'Buku berhasil ditambahkan',
            'data' => $book
        ], 201);
    }

    /**
     * Update buku berdasarkan ID
     */
    public function update(Request $request, $id)
    {
        $book = Book::findOrFail($id);

        $request->validate([
            'title' => 'sometimes|required|string',
            'author' => 'sometimes|required|string',
            'description' => 'nullable|string',
            'category_id' => 'sometimes|required|exists:categories,id',
        ]);

        $book->update($request->all());

        // Load relasi category supaya response lengkap
        $book->load('category');

        return response()->json([
            'message' => 'Buku berhasil diupdate',
            'data' => $book
        ]);
    }

    /**
     * Hapus buku berdasarkan ID
     */
    public function destroy($id)
    {
        $book = Book::findOrFail($id);
        $book->delete();

        return response()->json([
            'message' => 'Buku berhasil dihapus'
        ]);
=======
    public function index()
    {
        $books = Book::with('category')->get();
        return response()->json(['data' => $books], 200);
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

    public function update(Request $request, $id)
    {
        $book = Book::find($id);
        
        if (!$book) {
            return response()->json(['message' => 'Buku tidak ditemukan'], 404);
        }

        $book->update($request->all());
        return response()->json(['message' => 'Buku berhasil diupdate', 'data' => $book], 200);
    }

    public function destroy($id)
    {
        $book = Book::find($id);
        
        if (!$book) {
            return response()->json(['message' => 'Buku tidak ditemukan'], 404);
        }

        $book->delete();
        return response()->json(['message' => 'Buku berhasil dihapus'], 200);
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
    }
}