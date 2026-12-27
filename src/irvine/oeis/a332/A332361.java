package irvine.oeis.a332;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A332361 Consider a partition of the triangle with vertices (0, 0), (1, 0), (0, 1) by the lines a_1*x_1 + a_2*x_2 = 1, where (x_1, x_2) is in {1, 2,...,m} X {1, 2,...,n}, m &gt;= 1, n &gt;= 1. Triangle read by rows: T(m,n) = number of vertices in the partition, for m &gt;= n &gt;= 1.
 * @author Gregory Morse
 */
public class A332361 extends LambdaTriangle {

  private A332361(final A332359 edges, final A332357 cells) {
    super(1, 1, 1, (m, n) -> edges.a(m, n).subtract(cells.a(m, n)).add(1));
  }

  /** Construct the sequence. */
  public A332361() {
    this(new A332359(), new A332357());
  }
}
