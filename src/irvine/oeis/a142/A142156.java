package irvine.oeis.a142;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003319;
import irvine.oeis.triangle.Triangle;

/**
 * A142156 Triangle T(n,k)= n! if k=0, T(n,k) = -(n-k)!*A003319(k) if k &gt; 0.
 * @author Gregory Morse
 */
public class A142156 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(new A003319());

  /** Construct the sequence. */
  public A142156() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Functions.FACTORIAL.z(n) : mA.a(k).multiply(Functions.FACTORIAL.z(n - k)).negate();
  }
}
