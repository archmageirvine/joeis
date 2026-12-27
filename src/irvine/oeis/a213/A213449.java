package irvine.oeis.a213;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A213449 Denominators of higher order Bernoulli numbers.
 * @author Gregory Morse
 */
public class A213449 extends Sequence0 {

  private final List<Q[]> mPolynomials = new ArrayList<>();
  private int mN = -1;

  /** Construct the sequence. */
  public A213449() {
    mPolynomials.add(new Q[] {Q.ONE});
  }

  private void append() {
    final int n = mPolynomials.size();
    final Q[] row = new Q[n + 1];
    Arrays.fill(row, Q.ZERO);
    // Differentiate the exponential generating function (x/(exp(x)-1))^y.
    for (int j = 1; j <= n; ++j) {
      if (j == 1 || (j & 1) == 0) {
        final Q b = j == 1 ? new Q(-1, 2) : Functions.BERNOULLI.q(j).divide(-j);
        final Q scale = b.multiply(Binomial.binomial(n - 1, j - 1));
        final Q[] prior = mPolynomials.get(n - j);
        for (int k = 0; k < prior.length; ++k) {
          row[k + 1] = row[k + 1].add(prior[k].multiply(scale));
        }
      }
    }
    mPolynomials.add(row);
  }

  @Override
  public Z next() {
    final int degree = 2 * ++mN;
    while (mPolynomials.size() <= degree) {
      append();
    }
    Z den = Z.ONE;
    for (final Q c : mPolynomials.get(degree)) {
      den = den.lcm(c.den());
    }
    return den;
  }
}
