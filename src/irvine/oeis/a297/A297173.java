package irvine.oeis.a297;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A297173 Smallest difference between indices of prime divisors of n, or 0 if n is a prime power.
 * @author Gregory Morse
 */
public class A297173 extends LambdaSequence {

  /** Construct the sequence. */
  public A297173() {
    super(1, n -> {
      Z prev = null;
      Z min = Z.ZERO;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        final Z t = Functions.PRIME_PI.z(p);
        if (prev != null) {
          final Z diff = t.subtract(prev);
          min = min.isZero() ? diff : min.min(diff);
        }
        prev = t;
      }
      return min;
    });
  }
}
