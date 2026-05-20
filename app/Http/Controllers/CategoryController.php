<?php

namespace App\Http\Controllers;

use App\Models\Category;
use Illuminate\Http\Request;

class CategoryController extends Controller
{
    public function getAll()
    {
        $categories = Category::all();
        return response()->json(['data' => $categories], 200);
    }

    public function getOne($id)
    {
        $category = Category::find($id);
        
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
    }
}