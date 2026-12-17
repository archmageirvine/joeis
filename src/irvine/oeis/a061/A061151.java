package irvine.oeis.a061;

import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A061151 1 + Sum_{n&gt;=1} a_n x^n = 1/Product_{n&gt;=1} (1+x^n)^prime(n).
 * @author Sean A. Irvine
 */
public class A061151 extends CachedSequence {

  private final MemoryFunction1<Z> mB = new MemoryFunction1<>() {
    @Override
    protected Z compute(final int n) {
      return Integers.SINGLETON.sumdiv(n, d -> Functions.PRIME.z(d).multiply(d).multiply(((n / d) & 1) == 0 ? 1 : -1));
    }
  };

  /** Construct the sequence. */
  public A061151() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    return Integers.SINGLETON.sum(1, n, k -> a(k - 1).multiply(mB.get(n - k + 1))).divide(n);
  }
}
