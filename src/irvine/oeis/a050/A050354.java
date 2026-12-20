package irvine.oeis.a050;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A050354 Number of ordered factorizations of n with one level of parentheses.
 * @author Sean A. Irvine
 */
public class A050354 extends CachedSequence {

  private final int mWeight;

  A050354(final int weight) {
    super(1);
    mWeight = weight;
  }

  /** Construct the sequence. */
  public A050354() {
    this(2);
  }

  @Override
  protected Z compute(final Z n) {
    Z sum = Z.ONE;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.equals(Z.ONE) && !d.equals(n)) {
        sum = sum.add(a(d).multiply(mWeight));
      }
    }
    return sum;
  }
}
