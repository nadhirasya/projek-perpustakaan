<?php

namespace App\Http\Controllers;

use App\Models\Category;
use Illuminate\Http\Request;

class CategoryController extends Controller
{
<<<<<<< HEAD
    public function create(Request $request)
    {
        $category = Category::create([
            'name' => $request->name,
            'description' => $request->description
        ]);

        return response()->json([
            'success' => true,
            'message' => 'Kategori buku berhasil ditambahkan',
            'data' => $category
        ]);
    }

    public function getAll()
    {
        $categories = Category::all();

        return response()->json([
            'success' => true,
            'message' => 'Daftar semua kategori perpustakaan',
            'data' => $categories
        ]);
=======
    public function getAll()
    {
        $categories = Category::all();
        return response()->json(['data' => $categories], 200);
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
    }

    public function getOne($id)
    {
        $category = Category::find($id);
<<<<<<< HEAD

        if (!$category) {
            return response()->json([
                'success' => false,
                'message' => 'Kategori tidak ditemukan'
            ], 404);
        }

        return response()->json([
            'success' => true,
            'message' => 'Detail kategori berhasil diambil',
            'data' => $category
        ]);
=======
        
        if (!$category) {
            return response()->json(['message' => 'Kategori tidak ditemukan'], 404);
        }
        return response()->json(['data' => $category], 200);
    }

    public function create(Request $request)
    {
        // Validasi ditangani middleware 'validate.category'
        $category = Category::create($request->all());
        return response()->json(['message' => 'Kategori berhasil dibuat', 'data' => $category], 201);
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
    }
}