package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.a158.A158893;
import irvine.oeis.triangle.Triangle;

/**
 * A145684 Triangle T(n,k) = 2^(1 + floor((n-1)/2)) * A158893(n,k+1).
 * @author Gregory Morse
 */
public class A145684 extends Triangle {

  private final A158893 mA = new A158893();

  /** Construct the sequence. */
  public A145684() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mA.next().shiftLeft(1 + n / 2);
  }
}
