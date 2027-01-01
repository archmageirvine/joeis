package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.a028.A028421;
import irvine.oeis.triangle.Triangle;

/**
 * A136426 Triangle T(n,0)=0 and T(n,k) = -A028421(n-1,k-1), 0&lt;k&lt;=n.
 * @author Gregory Morse
 */
public class A136426 extends Triangle {

  private final A028421 mA = new A028421();

  /** Construct the sequence. */
  public A136426() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ZERO : mA.next().negate();
  }
}
