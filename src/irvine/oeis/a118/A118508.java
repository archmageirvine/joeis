package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.triangle.Triangle;

/**
 * A118508 Triangle read by rows: R(n,k) = A002808(n) mod A002808(k), 0&lt;k&lt;=n.
 * @author Gregory Morse
 */
public class A118508 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(new A002808());

  /** Construct the sequence. */
  public A118508() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mA.a(n + 1).mod(mA.a(k + 1));
  }
}
