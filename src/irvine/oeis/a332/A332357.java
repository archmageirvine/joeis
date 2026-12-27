package irvine.oeis.a332;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A332357 Consider a partition of the triangle with vertices (0, 0), (1, 0), (0, 1) by the lines a_1*x_1 + a_2*x_2 = 1, where (x_1, x_2) is in {1, 2,...,m} X {1, 2,...,n}, m &gt;= 1, n &gt;= 1. Triangle read by rows: T(m,n) = number of cells (both 3-sided and 4-sided) in the partition, for m &gt;= n &gt;= 1.
 * @author Gregory Morse
 */
public class A332357 extends LambdaTriangle {

  private A332357(final A332354 triangles, final A332356 quadrilaterals) {
    super(1, 1, 1, (m, n) -> triangles.a(m, n).add(quadrilaterals.a(m, n)));
  }

  /** Construct the sequence. */
  public A332357() {
    this(new A332354(), new A332356());
  }
}
