package irvine.oeis.a100;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A100573 Smallest difference between distinct prime divisors of n, or 0 if n is a prime power.
 * @author Gregory Morse
 */
public class A100573 extends LambdaSequence {

  /** Construct the sequence. */
  public A100573() {
    super(1, n -> {
      Z prev = null;
      Z min = Z.ZERO;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        final Z t = p;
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
