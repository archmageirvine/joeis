package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.triangle.Triangle;

/**
 * A176700 Triangle T(n,m) = 2+A176697(n)-A176697(m)-A176697(n-m) read along rows 0&lt;=m&lt;=n.
 * @author Gregory Morse
 */
public class A176700 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(new A176697());

  /** Construct the sequence. */
  public A176700() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mA.a(n).add(2).subtract(mA.a(k)).subtract(mA.a(n - k));
  }
}
