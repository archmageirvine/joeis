package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A108723 Triangle read by rows: T(n,k) is number of permutations of [n] with ascending runs consisting of consecutive integers and having k fixed points.
 * @author Gregory Morse
 */
public class A108723 extends BaseTriangle {

  /** Construct the sequence. */
  public A108723() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf((n & 1) == 0 ? 5 : 4).shiftLeft(n).subtract(8).divide(12);
    }
    return ((n - k) & 1) == 0 ? Z.ONE.shiftLeft(n - k - 2) : Z.ZERO;
  }
}
