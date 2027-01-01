package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.triangle.Triangle;

/**
 * A181550 T(n,k) = floor(n/k)*A181549(k), triangle read by rows.
 * @author Gregory Morse
 */
public class A181550 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(new A181549());

  /** Construct the sequence. */
  public A181550() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mA.a(k + 1).multiply((n + 1) / (k + 1));
  }
}
