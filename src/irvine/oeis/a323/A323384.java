package irvine.oeis.a323;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323384 Smallest number with exactly n divisors in Eisenstein integers.
 * @author Gregory Morse
 */
public class A323384 extends LambdaSequence {

  /** Construct the sequence. */
  public A323384() {
    super(1, n -> {
      final Z value = Z.valueOf(n);
      final Z[] divisors = Jaguar.factor(value).divisorsSorted();
      Z best = null;
      for (final Z ramified : divisors) {
        if (ramified.isOdd()) {
          final Z rest = value.divide(ramified);
          final Z powerOfThree = Z.THREE.pow(ramified.subtract(1).divide2());
          for (final Z split : divisors) {
            if (split.compareTo(rest) > 0) {
              break;
            }
            final Z[] sr = split.sqrtAndRemainder();
            if (sr[1].isZero() && rest.mod(split).isZero()) {
              final Z inertPart = DivisorCountMinimum.compute(rest.divide(split), 2, Integer.MAX_VALUE, p -> p % 3 == 2).value();
              final Z splitPart = DivisorCountMinimum.compute(sr[0], 7, Integer.MAX_VALUE, p -> p % 3 == 1).value();
              final Z result = powerOfThree.multiply(inertPart).multiply(splitPart);
              best = best == null ? result : best.min(result);
            }
          }
        }
      }
      return best;
    });
  }
}
