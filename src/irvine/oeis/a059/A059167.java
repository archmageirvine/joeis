package irvine.oeis.a059;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.memory.MemorySequence;

/**
 * A059167 Number of n-node labeled graphs without endpoints.
 * @author Sean A. Irvine
 */
public class A059167 extends CachedSequence {

  private final MemorySequence mB = MemorySequence.cachedSequence(new A059166());

  /** Construct the sequence. */
  public A059167() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    return Integers.SINGLETON.sum(0, n - 1, k -> Binomial.binomial(n - 1, k).multiply(mB.a(k + 1)).multiply(a(n - k - 1)));
  }
}
