package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.a003.A003319;
import irvine.oeis.triangle.Triangle;

/**
 * A104984 Matrix inverse of triangle A104980.
 * @author Gregory Morse
 */
public class A104984 extends Triangle {

  private final A003319 mConnected = new A003319();

  /** Construct the sequence. */
  public A104984() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return n == k ? Z.ONE : n == k + 1 ? Z.valueOf(-n) : mConnected.a(n - k).negate();
  }
}
