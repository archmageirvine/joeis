package irvine.oeis.a062;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A062537 Nodes in riff (rooted index-functional forest) for n.
 * @author Sean A. Irvine
 */
public class A062537 extends CachedSequence {

  /** Construct the sequence. */
  public A062537() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ZERO;
    }
    final FactorSequence fs = Jaguar.factor(n);
    Z sum = Z.ZERO;
    for (final Z p : fs.toZArray()) {
      sum = sum.add(a(Functions.PRIME_PI.i(p))).add(a(fs.getExponent(p)).add(1));
    }
    return sum;
  }
}
