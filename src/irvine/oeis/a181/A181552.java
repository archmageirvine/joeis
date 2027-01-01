package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.triangle.Triangle;

/**
 * A181552 T(n,k) = gcd(n,k) A181549(k), triangle read by rows.
 * @author Gregory Morse
 */
public class A181552 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(new A181549());

  /** Construct the sequence. */
  public A181552() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mA.a(k + 1).multiply(Functions.GCD.i(n + 1, k + 1));
  }
}
