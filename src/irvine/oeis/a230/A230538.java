package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.prime.AbundancySequence;

/**
 * A230538 Numbers whose abundancy sigma(n)/n is a rational fourth power.
 * @author Georg Fischer
 */
public class A230538 extends AbundancySequence {

  @Override
  protected void generate(final Z limit) {
    // For a reduced fourth power (a/b)^4, b^4 divides the number.
    // The harmonic sum through limit is at most bitLength(limit).
    for (long b = 1; ; ++b) {
      final Z den = Z.valueOf(b).pow(4);
      if (den.compareTo(limit) > 0) {
        return;
      }
      // If there are fewer multiples of b^4 than possible numerators,
      // test sigma(b^4 k) = k a^4 directly.
      if (den.multiply(b).compareTo(limit) > 0) {
        final Z sigma = Functions.SIGMA1.z(den);
        long k = 1;
        for (Z n = den; n.compareTo(limit) <= 0; n = n.add(den), ++k) {
          final Z sum = Functions.GCD.l(b, k) == 1 ? sigma.multiply(Functions.SIGMA1.z(k)) : Functions.SIGMA1.z(n);
          if (sum.mod(k) == 0) {
            final Z power = sum.divide(k);
            if (power.sqrt().sqrt().pow(4).equals(power)) {
              add(n);
            }
          }
        }
        continue;
      }
      final Z max = den.multiply(limit.bitLength());
      for (long a = b; ; ++a) {
        final Z num = Z.valueOf(a).pow(4);
        if (num.compareTo(max) > 0) {
          break;
        }
        if (Functions.GCD.l(a, b) == 1) {
          include(new Q(num, den), limit);
        }
      }
    }
  }
}
