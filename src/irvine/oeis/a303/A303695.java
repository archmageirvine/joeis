package irvine.oeis.a303;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A303695 a(n) is the sum of divisors d of n such that bigomega(d) is a divisor of bigomega(n) where bigomega(x) is A001222(x), the number of prime divisors of x counted with multiplicity.
 * @author Gregory Morse
 */
public class A303695 extends LambdaSequence {

  /** Construct the sequence. */
  public A303695() {
    super(1, n -> {
      final long omega = Functions.BIG_OMEGA.l(n);
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (n == 1 || (!Z.ONE.equals(d) && omega % Functions.BIG_OMEGA.l(d) == 0)) {
          sum = sum.add(d);
        }
      }
      return sum;
    });
  }
}
