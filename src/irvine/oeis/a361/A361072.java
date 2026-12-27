package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A361072 Number of assembly trees for the complete tripartite graph K_{n,n,n}.
 * @author Gregory Morse
 */
public class A361072 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    // Inclusion-exclusion over pairs of sibling leaves of the same color.
    // The coefficient of x^k counts signed k-matchings within a single part.
    final Polynomial<Z> matchings = RING.empty();
    Z term = Z.ONE;
    matchings.add(term);
    for (int k = 1; 2 * k <= mN; ++k) {
      term = term.multiply(mN - 2L * k + 1).multiply(mN - 2L * k + 2).divide(-2L * k);
      matchings.add(term);
    }
    final Polynomial<Z> choices = RING.pow(matchings, 3);
    Z sum = Z.ZERO;
    for (int k = 0; k <= choices.degree(); ++k) {
      // Contracting k prescribed pairs leaves 3n-k labeled leaves.
      sum = sum.add(choices.coeff(k).multiply(Functions.MULTIFACTORIAL.z(2, 6L * mN - 2L * k - 3)));
    }
    return sum;
  }
}
