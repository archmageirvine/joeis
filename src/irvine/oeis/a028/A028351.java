package irvine.oeis.a028;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A028351 Dimension of invariant subspace of Lie polynomials of degree 2n under action of SL_2(C) on free Lie algebra of rank 2.
 * @author Gregory Morse
 */
public class A028351 extends Sequence1 {

  private int mN = 0;

  // Multigraded Witt formula for the multiplicity with k copies of one letter.
  private Z multiplicity(final int n, final int k) {
    Z sum = Z.ZERO;
    for (final Z dd : Jaguar.factor(Functions.GCD.i(n, k)).divisors()) {
      final int d = dd.intValueExact();
      sum = sum.add(Binomial.binomial(n / d, k / d).multiply(Functions.MOBIUS.i(d)));
    }
    return sum.divide(n);
  }

  @Override
  public Z next() {
    // The trivial multiplicity is the difference of weights 0 and 2.
    ++mN;
    return multiplicity(2 * mN, mN).subtract(multiplicity(2 * mN, mN - 1));
  }
}
