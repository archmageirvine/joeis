package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.triangle.Triangle;

/**
 * A110504 Triangle, read by rows, which equals the matrix logarithm of the triangle A110503.
 * @author Gregory Morse
 */
public class A110504 extends Triangle {

  // The published entries include the factor (n-k)!.
  private final DirectSequence mColumn = DirectSequence.create(new A110505());

  @Override
  protected Z compute(final int n, final int k) {
    return mColumn.a(n - k).multiply((k & 1) == 0 ? 1 : -1);
  }
}
