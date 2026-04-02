<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class MemberProfile extends Model
{
    protected $fillable = ['user_id', 'phone', 'address', 'date_of_birth'];

    // relasi ke tabel user 
    public function user()
    {
        return $this->belongsTo(User::class);
    }
}