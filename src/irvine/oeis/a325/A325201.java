package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A325201 Square array whose entry A(n,k) is the number of labeled rooted trees on a set of size n where each node has at most k neighbors that are further away from the root than the node itself, for n &gt;= 0, k &gt;= 0, read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A325201 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return count(n, k);
  }

  /**
   * Count labeled rooted trees with at most k children at each vertex.
   * @param n number of vertices
   * @param k maximum number of children
   * @return the number of trees, with the table's zero boundaries
   */
  public static Z count(final int n, final int k) {
    if (n == 0 || k == 0) {
      return Z.ZERO;
    }
    if (k >= n - 1) {
      return Z.valueOf(n).pow(n - 1);
    }
    if (k == 1) {
      return Functions.FACTORIAL.z(n);
    }
    // Let E be the truncated exponential and B=E^n. Use E*B'=n*E'*B
    // to compute the coefficients scaled by their factorials.
    final Z[] b = new Z[n];
    b[0] = Z.ONE;
    for (int i = 1; i < n; ++i) {
      Z sum = Z.ZERO;
      Z choose = Z.ONE;
      for (int j = 1; j <= Math.min(k, i); ++j) {
        final Z next = choose.multiply(i - j).divide(j);
        sum = sum.add(choose.multiply(n).subtract(next).multiply(b[i - j]));
        choose = next;
      }
      b[i] = sum;
    }
    return b[n - 1];
  }

  /** Construct the sequence. */
  public A325201() {
    super(1, 0, 0, -1);
  }
}
