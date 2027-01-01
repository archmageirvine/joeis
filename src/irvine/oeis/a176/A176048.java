package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005185;
import irvine.oeis.triangle.Triangle;

/**
 * A176048 Triangle t(n,m) = A005185(m+1)+A005185(n-m+1)-A005185(n+1), read by rows 0&lt;=m&lt;=n.
 * @author Gregory Morse
 */
public class A176048 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(new A005185());

  /** Construct the sequence. */
  public A176048() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mA.a(k + 1).add(mA.a(n - k + 1)).subtract(mA.a(n + 1));
  }
}
