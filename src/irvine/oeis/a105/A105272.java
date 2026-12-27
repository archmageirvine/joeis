package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;
import irvine.util.Permutation;

/**
 * A105272 Array T(n,k) (k &gt;= 1, n &gt;= k) read by antidiagonals (see definition in Comments lines).
 * @author Gregory Morse
 */
public class A105272 extends LambdaTriangle {

  /** Construct the sequence. */
  public A105272() {
    super(1, 1, 1, A105272::order);
  }

  /**
   * Order of the permutation obtained by reading columns from right to left.
   * @param n number of elements
   * @param k window width
   * @return order of the permutation
   */
  public static Z order(final int n, final int k) {
    final int[] p = new int[n];
    int pos = 0;
    for (int col = k - 1; col >= 0; --col) {
      for (int i = col; i < n; i += k) {
        p[pos++] = i;
      }
    }
    return Permutation.order(p);
  }
}
