#include <iostream>

using namespace std;

class photoframe;

class photo {
    int w, l;

public:
    photo() {
        w = 0;
        l = 0;
    }

    photo(int x, int y) {
        w = x;
        l = y;
    }

    int getW() {
        return w;
    }

    int getL() { 
        return l;
    }

     friend photoframe operator+( photo& p, int i); 
};

class photoframe {
    int w, l;

public:
    photoframe() {
        w = 0;
        l = 0;
    }

    photoframe(int x, int y) {
        w = x;
        l = y;
    }

    int getW() {
        return w;
    }

    int getL() { 
        return l;
    }

  
};


photoframe operator+(photo& p, int i) {
    photoframe f(p.w + i, p.l + i);
    return f;
}

int main() {
    photo p(3, 2);
    photoframe f;
    f = p + 2;
    cout << "Photoframe width: " << f.getW() << " length: " << f.getL();

    return 0;
}