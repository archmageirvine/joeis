package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.triangle.WythoffRows;
import irvine.oeis.triangle.WythoffRows.Array;

/**
 * A144148 Weight array W={w(i,j)} of the Wythoff array A035513.
 * @author Gregory Morse
 */
public class A144148 extends Array {

  private static Z weight(final long n, final long k) {
    return WythoffRows.value(n, k).subtract(WythoffRows.value(n - 1, k))
      .subtract(WythoffRows.value(n, k - 1)).add(WythoffRows.value(n - 1, k - 1));
  }

  /** Construct the sequence. */
  public A144148() {
    super(A144148::weight);
  }
}
