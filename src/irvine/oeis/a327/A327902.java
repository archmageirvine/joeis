package irvine.oeis.a327;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a326.A326567;

/**
 * A327902 Nonprime squarefree numbers whose prime indices all have the same average of prime indices (A326567/A326568).
 * @author Gregory Morse
 */
public class A327902 extends FilterNumberSequence {

  private A327902(final A326567 mean) {
    super(1, 1, n -> {
      if (n == 1) {
        return true;
      }
      final FactorSequence fs = Jaguar.factor(n);
      if (fs.omega() < 2 || fs.maxExponent() > 1 || (n & 1) == 0) {
        return false;
      }
      Q value = null;
      for (final Z p : fs.toZArray()) {
        final Q q = mean.mean(Functions.PRIME_PI.l(p));
        if (value != null && !value.equals(q)) {
          return false;
        }
        value = q;
      }
      return true;
    });
  }

  /** Construct the sequence. */
  public A327902() {
    this(new A326567());
  }
}
