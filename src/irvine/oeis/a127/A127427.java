package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A127427 a(n) = v_3( (6n)! ) - v_3( (3n)! ), where v_3(N) is the 3-adic valuation A007949(N).
 * @author Sean A. Irvine
 */
public class A127427 extends CachedSequence {

  /** Construct the sequence. */
  public A127427() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 0 ? Z.ZERO : a((n + 1) / 3).add(n);
  }
}
