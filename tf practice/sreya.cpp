#include <iostream>

using namespace std;

class frame;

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

    int getW()  {
        return w;
    }

    int getL() {
        return l;
    }
};

class frame {
    int w, l;

public:
    frame() {
        w = 0;
        l = 0;
    }

    frame(int x, int y) {
        w = x;
        l = y;
    }

    int getW() {
        return w;
    }

    int getL()  {
        return l;
    }

    frame operator+(photo& p) {
        return frame(w + p.getW(), l + p.getL());
    }
};

int main() {
    photo p(3, 2);
    frame f;
    f = f + p;
    cout << "frame width: " << f.getW() << " length: " << f.getL();

    return 0;
}