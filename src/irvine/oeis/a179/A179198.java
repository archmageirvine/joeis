package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.triangle.Triangle;

/**
 * A179198 Matrix log of triangle A030528, where A030528(n,k) = C(k,n-k).
 * @author Gregory Morse
 */
public class A179198 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(0, new A179199());

  /** Construct the sequence. */
  public A179198() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mA.a(n - k).multiply(k + 1);
  }
}
