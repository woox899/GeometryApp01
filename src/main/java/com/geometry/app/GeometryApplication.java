package com.geometry.app;

import com.geomerty.threed.Cube;
import com.geomerty.threed.Sphere;
import com.geomerty.threed.ThreeDimensionalShape;
import com.geometry.shapes.Circle;
import com.geometry.shapes.Rectangle;
import com.geometry.shapes.Shape;
import com.geometry.shapes.Triangle;
import com.geometry.utils.GeometryUtils;

public class GeometryApplication {
    public static void main(String[] args) {
        // Создание объектов фигур
        // Двумерные фигуры
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        Shape triangle = new Triangle(3.0, 4.0, 5.0);

        // Трехмерные фигуры
        ThreeDimensionalShape cube = new Cube(12.0);
        ThreeDimensionalShape sphere = new Sphere(8.5);

        // Вывод информации о фигурах
        // Двумерные
        System.out.println("=== Geometry Library ===");
        printShapeInfo("Circle", circle);
        printShapeInfo("Rectangle", rectangle);
        printShapeInfo("Triangle", triangle);

        // Трехмерные
        printThreeDimensionalShapeInfo("Cube", cube);
        printThreeDimensionalShapeInfo("Sphere", sphere);

        // Использование GeometryUtils
        System.out.println("\n=== GeometryUtils Demo ===");
        System.out.println("Comparison: " + GeometryUtils.compareShapes(circle, rectangle));
        System.out.printf("Total area: %.2f%n", GeometryUtils.calculateTotalArea(circle, rectangle, triangle));
        System.out.printf("Circle area in square feet: %.2f%n",
                GeometryUtils.convertSquareMetersToSquareFeet(circle.calculateArea()));

        System.out.println("\n=== ПЛОТНОСТЬ (новая функциональность) ===");
        System.out.println("Плотность куба: " + cube.calculateDensity(100.0));
        System.out.println("Плотность сферы: " + sphere.calculateDensity(200.0));
    }

    private static void printShapeInfo(String shapeName, Shape shape) {
        System.out.println("\n" + shapeName + ":");
        System.out.printf("Area: %.2f%n", shape.calculateArea());
        System.out.printf("Perimeter: %.2f%n", shape.calculatePerimeter());
        System.out.println("Info: " + shape.getShapeInfo());
    }

    private static void printThreeDimensionalShapeInfo(String shapeName, ThreeDimensionalShape shape) {
        System.out.println("\n" + shapeName + ":");
        System.out.printf("Surface area: %.2f%n", shape.calculateSurfaceArea());
        System.out.printf("Volume: %.2f%n", shape.calculateVolume());
        System.out.println("Info: " + shape.getShapeType());
    }
}