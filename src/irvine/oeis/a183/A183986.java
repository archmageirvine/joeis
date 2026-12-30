package irvine.oeis.a183;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A183986 T(n,k) = 1/4 the number of (n+1) X (k+1) binary arrays with all 2 X 2 subblock sums the same.
 * @author Gregory Morse
 */
public class A183986 extends LambdaArray {

  private static Z contribution(final int n) {
    return Z.ONE.shiftLeft(n - 1).add(Z.ONE.shiftLeft((n - 1) / 2)).add(Z.ONE.shiftLeft(n / 2)).subtract(1);
  }

  /** Construct the sequence. */
  public A183986() {
    super(1, 1, 1, 1, (n, k) -> contribution(n).add(contribution(k)));
  }
}
