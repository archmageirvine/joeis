package irvine.oeis.a302;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A302252 Smallest number with exactly n divisors in Gaussian integers.
 * @author Gregory Morse
 */
public class A302252 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    final Z[] divisors = Jaguar.factor(n).divisorsSorted();
    Z best = null;
    // The ramified prime contributes an odd factor 2*e+1 to the divisor count.
    // Inert primes contribute e+1; split primes contribute (e+1)^2.
    for (final Z two : divisors) {
      if (two.isOdd()) {
        final Z rest = n.divide(two);
        final Z powerOfTwo = Z.TWO.pow(two.subtract(1).divide2());
        for (final Z split : divisors) {
          if (split.compareTo(rest) > 0) {
            break;
          }
          final Z[] sr = split.sqrtAndRemainder();
          if (sr[1].isZero() && rest.mod(split).isZero()) {
            final Z inertPart = DivisorCountMinimum.compute(rest.divide(split), 3, Integer.MAX_VALUE, p -> (p & 3) == 3).value();
            final Z splitPart = DivisorCountMinimum.compute(sr[0], 5, Integer.MAX_VALUE, p -> (p & 3) == 1).value();
            final Z candidate = powerOfTwo.multiply(inertPart).multiply(splitPart);
            best = best == null ? candidate : best.min(candidate);
          }
        }
      }
    }
    return best;
  }
}
