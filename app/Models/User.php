<?php

namespace App\Models;

<<<<<<< HEAD
// use Illuminate\Contracts\Auth\MustVerifyEmail;
=======
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
use Database\Factories\UserFactory;
use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Foundation\Auth\User as Authenticatable;
use Illuminate\Notifications\Notifiable;
use App\Models\Loan;
<<<<<<< HEAD

class User extends Authenticatable
=======
use Tymon\JWTAuth\Contracts\JWTSubject;

class User extends Authenticatable implements JWTSubject 
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
{
    /** @use HasFactory<UserFactory> */
    use HasFactory, Notifiable;

<<<<<<< HEAD
    /**
     * The attributes that are mass assignable.
     *
     * @var list<string>
     */
=======
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
    protected $fillable = [
        'name',
        'email',
        'password',
        'role', 
    ];

<<<<<<< HEAD
    /**
     * The attributes that should be hidden for serialization.
     *
     * @var list<string>
     */
=======
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
    protected $hidden = [
        'password',
        'remember_token',
    ];

<<<<<<< HEAD
    /**
     * Get the attributes that should be cast.
     *
     * @return array<string, string>
     */
=======
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
    protected function casts(): array
    {
        return [
            'email_verified_at' => 'datetime',
            'password' => 'hashed',
        ];
    }

    public function loans() {
        return $this->hasMany(Loan::class);
    }
<<<<<<< HEAD
}
=======

    // --- Dua fungsi wajib untuk JWT ---
    public function getJWTIdentifier()
    {
        return $this->getKey();
    }

    public function getJWTCustomClaims()
    {
        return [];
    }
}
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
