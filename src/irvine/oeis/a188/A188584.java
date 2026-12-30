package irvine.oeis.a188;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A188584 Numerator in first column of matrix exponential of A175992.
 * @author Gregory Morse
 */
public class A188584 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(mN);
    Q sum = Q.ZERO;
    // Inclusion-exclusion removes empty factors from ordered factorizations.
    for (int k = 1; k <= fs.bigOmega(); ++k) {
      Z count = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        Z ways = Binomial.binomial(k, j);
        for (final Z p : fs.toZArray()) {
          ways = ways.multiply(Binomial.binomial(j + fs.getExponent(p) - 1, j - 1));
        }
        count = count.signedAdd(((k - j) & 1) == 0, ways);
      }
      sum = sum.add(new Q(count, Functions.FACTORIAL.z(k)));
    }
    return sum.num();
  }
}
