package irvine.oeis.a167;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A167865 Number of partitions of n into distinct parts greater than 1, with each part divisible by the next.
 * @author Gregory Morse
 */
public class A167865 extends CachedSequence {

  /** Construct the sequence. */
  public A167865() {
    super(0);
  }

  @Override
  protected Z compute(final Z n) {
    if (n.isZero()) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.equals(n)) {
        sum = sum.add(a(d.subtract(1)));
      }
    }
    return sum;
  }
}
