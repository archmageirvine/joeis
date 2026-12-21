package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A368521 Triangular array T, read by rows: T(n,k) = number of sums |x-y| + |y-z| - |x-z| = k, where x,y,z are in {1,2,...,n}.
 * @author Gregory Morse
 */
public class A368521 extends LambdaTable {

  static Z count(final int n, final int k) {
    // For positive excess 2k, y lies k places outside the interval spanned by x and z.
    return k == 0 ? Z.valueOf(n).multiply((long) n * n + 3L * n - 1).divide(3) : Z.valueOf(n - k).square().multiply2();
  }

  /** Construct the sequence. */
  public A368521() {
    super(1, 1, n -> new Integer[] {0, n - 1}, A368521::count);
  }
}
