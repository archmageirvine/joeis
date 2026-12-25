package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A179901 Triangle read by rows, antidiagonals of an array generated from (1, r, r, r, ...) convolved with (1, 0, r, r, r, ...).
 * @author Gregory Morse
 */
public class A179901 extends BaseTriangle {
  /** Construct the sequence. */
  public A179901() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final long r = n + 1L - k;
    if (k <= 2) {
      return k == 1 ? Z.ONE : Z.valueOf(r);
    }
    return Z.valueOf(r).square().multiply(k - 3).add(2 * r);
  }
}
