package irvine.oeis.a262;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A262301 Number of normal linear lambda terms of size n with no free variables.
 * @author Gregory Morse
 */
public class A262301 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mTerms = new ArrayList<>(Collections.singletonList(RING.zero()));
  private final List<Polynomial<Z>> mInverse = new ArrayList<>(Collections.singletonList(RING.one()));

  @Override
  public Z next() {
    // F - dF/dt = x*t/(1-F). Solve one coefficient of x at a time,
    // resolving the polynomial in t from its highest degree down.
    final int n = mTerms.size();
    final Polynomial<Z> previous = mInverse.get(n - 1);
    final Z[] coefficients = new Z[n + 1];
    coefficients[n] = previous.coeff(n - 1);
    for (int k = n - 1; k >= 0; --k) {
      final Z rhs = k == 0 ? Z.ZERO : previous.coeff(k - 1);
      coefficients[k] = rhs.add(coefficients[k + 1].multiply(k + 1));
    }
    mTerms.add(Polynomial.create(coefficients));
    Polynomial<Z> inverse = RING.zero();
    for (int k = 1; k <= n; ++k) {
      inverse = RING.add(inverse, RING.multiply(mTerms.get(k), mInverse.get(n - k)));
    }
    mInverse.add(inverse);
    return coefficients[0];
  }
}
