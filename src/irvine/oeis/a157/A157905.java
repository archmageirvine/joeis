package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000055;
import irvine.oeis.triangle.Triangle;

/**
 * A157905 Triangle read by rows, T(n,k) = A000055(n-k) * (A157904 * 0^(n-k)).
 * @author Gregory Morse
 */
public class A157905 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(new A000055());
  private final DirectSequence mB = DirectSequence.create(new A157904());

  /** Construct the sequence. */
  public A157905() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mA.a(n - k).multiply(k == 0 ? Z.ONE : mB.a(k - 1));
  }
}
