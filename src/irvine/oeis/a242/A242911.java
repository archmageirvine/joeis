package irvine.oeis.a242;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A242911 Half the number of compositions of n into exactly two different parts with equal multiplicities.
 * @author Gregory Morse
 */
public class A242911 extends AbstractSequence {

  private long mN = 2;

  /** Construct the sequence. */
  public A242911() {
    super(3);
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      final long m = d.longValueExact();
      final long pairs = (mN / m - 1) / 2;
      if (pairs > 0) {
        sum = sum.add(Binomial.binomial(2 * m - 1, m).multiply(pairs));
      }
    }
    return sum;
  }
}
