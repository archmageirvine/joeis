package irvine.oeis.a026;

import irvine.math.MemoryFunction;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A026865 Number of labeled chain graphs.
 * @author Sean A. Irvine
 */
public class A026865 extends CachedSequence {

  private static final class KFunction extends MemoryFunction<Integer, Z> {
    @Override
    protected Z compute(final Integer n) {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int r = 0; r < n; ++r) {
        sum = sum.add(Binomial.binomial(n, r).multiply(getValue(r)).shiftLeft((long) (n - r) * (n - r - 1) / 2));
      }
      return sum.negate();
    }
  }

  private final KFunction mK = new KFunction();

  /** Construct the sequence. */
  public A026865() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int r = 1; r <= n; ++r) {
      sum = sum.add(Binomial.binomial(n, r).multiply(mK.getValue(r)).multiply(a(n - r)).shiftLeft((long) r * (n - r)));
    }
    return sum.negate();
  }
}
