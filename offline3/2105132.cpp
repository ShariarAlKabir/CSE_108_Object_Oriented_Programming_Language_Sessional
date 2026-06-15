#include<iostream>
// your code
using namespace std;

class Point2D
{
    double x,y;
public:
    Point2D()
    {
        x = 0;
        y = 0;
    }
    Point2D(double x, double y);
    void setX(double x);
    void setY(double y);
    double getX();
    double getY();
    void print();
    ~Point2D();
    // your code
    Point2D operator+(Point2D oper){
        Point2D res;
        res.x=x+oper.x;
        res.y=y+oper.y;
        return res;
    }
    Point2D operator*(double oper){
        Point2D res;
        res.x=x*oper;
        res.y=y*oper;
        return res;
    }
    bool operator==(Point2D oper){
        return x==oper.x&&y==oper.y;
    }
    bool operator!=(Point2D oper){
        return x!=oper.x||y!=oper.y;
    }
};

Point2D::Point2D(double argx,double argy)
{
    x = argx;
    y = argy;
}

void Point2D::setX(double argx)
{
    x=argx;
}

void Point2D::setY(double argy)
{
    y = argy;
}

double Point2D::getX()
{
    return x;
}

double Point2D::getY()
{
    return y;
}

void Point2D::print()
{
    cout << "(" << x << "," << y << ")";
}

Point2D::~Point2D()
{
    x = 0;
    y = 0;
}

// your code

class Circle
{
    Point2D center;
    double radius;
public:
    Circle();
    Circle(Point2D c, double r);
    void setCenter(Point2D c);
    void setRadius(double r);
    Point2D getCenter();
    double getRadius();
    void print();
    ~Circle();
    // your code
    Circle operator+(Point2D point){
        Circle res;
        res.center=center+point;
        res.radius=radius;
        return res;
        
    }
    Circle operator*(double oper){
        Circle res;
        res.center=center*oper;
        res.radius=radius*oper;
        return res;
    }
    Circle operator+(Circle oper){
        double alpha=radius/(radius+oper.radius);
        Circle res;
        res.center=center*alpha+oper.center*(1-alpha);
        res.radius=radius+oper.radius;
        return res;
    }
    Circle operator-(Circle oper){
        double alpha=radius/(radius+oper.radius);
        Circle res;
        res.center=center*alpha+oper.center*(1-alpha);
        res.radius=radius-oper.radius;
        return res;
    }
    bool operator==(Circle oper){
        return radius==oper.radius&&center==oper.center;
    }
    bool operator>(Circle oper){
        return radius>oper.radius;
    }
    bool operator>=(Circle oper){
        return radius>=oper.radius;
    }
    bool operator<(Circle oper){
        return radius<oper.radius;
    }
    bool operator<=(Circle oper){
        return radius<=oper.radius;
    }
    Circle operator++(){
        radius++;
        return *this;
    }
    Circle operator++(int n){
        Circle res=*this;
        radius++;
        return res;
    }
};

Circle:: Circle()
{
    center.setX(0);
    center.setY(0);
    radius=0;
}

Circle::Circle(Point2D c, double r)
{
    center.setX(c.getX());
    center.setY(c.getY());
    radius=r;
}

void Circle::setCenter(Point2D c)
{
    center.setX(c.getX());
    center.setY(c.getY());
}

void Circle::setRadius(double r)
{
    radius=r;
}
Point2D Circle::getCenter()
{
    return center;
}
double Circle::getRadius()
{
    return radius;
}

void Circle::print()
{
    cout << "[Center: ";
    center.print();
    cout << " Radius: " << radius;
    cout<<"]";
}

Circle::~Circle()
{
    center.setX(0);
    center.setY(0);
    radius=0;
}

// your code

class Rectangle
{
    Point2D topRightPoint,bottomLeftPoint;
public:
    Rectangle();
    Rectangle(Point2D oneCorner,Point2D anotherCorner);
    void setTopRightPoint(Point2D oneCorner);
    void setbottomLeftPoint(Point2D anotherCorner);
    Point2D getTopRightPoint();
    Point2D getBottomLeftPoint();
    void print();
    ~Rectangle();
    Rectangle operator+(Point2D oper){
        Rectangle res;
        res.topRightPoint=topRightPoint+oper;
        res.bottomLeftPoint=bottomLeftPoint+oper;
        return res;
    }
    Rectangle operator*(double n){
        Rectangle res;
        res.topRightPoint=topRightPoint*n;
        res.bottomLeftPoint=bottomLeftPoint*n;
        return res;
    }
    // your code
};

Rectangle::Rectangle()
{
    topRightPoint.setX(0);
    topRightPoint.setY(0);
    bottomLeftPoint.setX(0);
    bottomLeftPoint.setY(0);
}
Rectangle::Rectangle(Point2D oneCorner,Point2D anotherCorner)
{
    topRightPoint=oneCorner;
    bottomLeftPoint=anotherCorner;
}

void Rectangle::setTopRightPoint(Point2D oneCorner)
{
    topRightPoint=oneCorner;
}
void Rectangle::setbottomLeftPoint(Point2D anotherCorner)
{
    bottomLeftPoint=anotherCorner;
}
Point2D Rectangle::getTopRightPoint()
{
    return topRightPoint;
}
Point2D Rectangle::getBottomLeftPoint()
{
    return bottomLeftPoint;
}

void Rectangle::print()
{
    cout<<"[Top Right Point: ";
    topRightPoint.print();
    cout<<"  Bottom left Point: ";
    bottomLeftPoint.print();
    cout<<"]";
}
Rectangle::~Rectangle()
{
    topRightPoint.setX(0);
    topRightPoint.setY(0);
    bottomLeftPoint.setX(0);
    bottomLeftPoint.setY(0);
}

// your code

int main()
{
    Point2D p1(5,10),p2(15,10),p3;
    Circle c1(p1,10),c2,c3;
    Rectangle r1(p1,p2),r2;
    p3=p1+p2;
    p3.print();
    double n;
    cout<<"Enter any real number: ";
    cin>>n;
    p3=p1*n;
    p3.print();
    if(p1==p2) cout<<"P1 and p2 are same point"<<endl;
    if(p1!=p2) cout<<"P1 and p2 are different point"<<endl;
    cout<<"Enter the x and y coordinates of any point"<<endl;
    double x,y;
    cin>>x>>y;
    p3.setX(x);
    p3.setY(y);
    c2=c1+p3;
    c2.print();
    cout<<endl<<"Enter any real number: ";
    cin>>n;
    c2=c1*n;
    c2.print();
    c3=c1+c2;
    c3.print();
    c3=c1-c2;
    c3.print();
    if(c1==c2) cout<<"C1 and C2 are same"<<endl;
    if(c1>c2) cout<<"C1 is greater than c2"<<endl;
    if(c1>=c2) cout<<"C1 is greater than  or equal to c2"<<endl;
    if(c1<c2) cout<<"c1 is less than c2"<<endl;
    if(c1<=c2) cout<<"c1 is less than or equal to c2"<<endl;
    c2=c1++;
    c1.print();
    c2=++c1;
    c1.print();
    r2=r1+p1;
    r2.print();
    cout<<endl<<"Enter any real number: ";
    cin>>n;
    r2=r1*n;
    r2.print();
    // your code
    return 0;
}
