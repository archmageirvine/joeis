package irvine.oeis.a138;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A138224 a(n) is the divisor of n that is nearest to tau(n), the number of divisors of n. In case of a tie, take the smaller of those two divisors.
 * @author Gregory Morse
 */
public class A138224 extends LambdaSequence {

  /** Construct the sequence. */
  public A138224() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z best = Z.ONE;
      for (final Z v : d) {
        if (Math.abs(v.longValue() - d.length) < Math.abs(best.longValue() - d.length)) {
          best = v;
        }
      }
      return best;
    });
  }
}
