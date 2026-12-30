package irvine.oeis.a363;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a033.A033950;

/**
 * A363085 Sum of the refactorable unitary divisors of n.
 * @author Gregory Morse
 */
public class A363085 extends Sequence1 {

  private final A033950 mRefactorable = new A033950();
  private long mN = 0;

  protected Z weight(final Z n, final Z d) {
    return d;
  }

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (d.gcd(n.divide(d)).isOne() && mRefactorable.is(d)) {
        sum = sum.add(weight(n, d));
      }
    }
    return sum;
  }
}
