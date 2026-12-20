package irvine.oeis.a007;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a187.A187272;

/**
 * A007055 Let S denote the palindromes in the language {0,1}*; a(n) = number of words of length n in the language SS.
 * @author Sean A. Irvine
 */
public class A007055 extends CachedSequence {

  protected Sequence r() {
    return new A187272();
  }

  private final DirectSequence mS = DirectSequence.create(0, r());

  /** Construct the sequence. */
  public A007055() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = mS.a(n);
    for (final Z dd : Jaguar.factor(n).divisors()) {
      final int d = dd.intValueExact();
      if (d < n) {
        sum = sum.subtract(a(d).multiply(Functions.PHI.l(n / d)));
      }
    }
    return sum;
  }
}
