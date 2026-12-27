package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A332356 Consider a partition of the triangle with vertices (0, 0), (1, 0), (0, 1) by the lines a_1*x_1 + a_2*x_2 = 1, where (x_1, x_2) is in {1, 2,...,m} X {1, 2,...,n}, m &gt;= 1, n &gt;= 1. Triangle read by rows: T(m,n) = number of quadrilateral cells in the partition, for m &gt;= n &gt;= 1.
 * @author Gregory Morse
 */
public class A332356 extends LambdaTriangle {

  private A332356(final A332351 half) {
    super(1, 1, 1, (m, n) -> n == 1 ? Z.ZERO : half.a(m, n).subtract(A332352.count(m, n)).subtract(m + n + 2L).divide2());
  }

  /** Construct the sequence. */
  public A332356() {
    this(new A332351());
  }
}
