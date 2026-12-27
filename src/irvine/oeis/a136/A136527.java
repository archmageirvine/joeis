package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.triangle.Triangle;

/**
 * A136527 Triangle read by rows: T(n,k) = greatest common divisor of n-th and k-th composite number, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A136527 extends Triangle {

  private final DirectSequence mComposites = DirectSequence.create(new A002808());

  /** Construct the sequence. */
  public A136527() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return mComposites.a(n + 1L).gcd(mComposites.a(k + 1L));
  }
}
