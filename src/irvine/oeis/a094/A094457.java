package irvine.oeis.a094;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A094457 a(n) is the largest number k &lt; n in a neighborhood of n defined by prime factorization, specifically, A127185(n,k) &lt;= 2.
 * @author Gregory Morse
 */
public class A094457 extends LambdaSequence {

  /** Construct the sequence. */
  public A094457() {
    super(2, n -> {
      long best = 1;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        best = Math.max(best, n / p.longValueExact() * (p.equals(Z.TWO) ? 1 : Functions.PRIME.l(Functions.PRIME_PI.l(p) - 1)));
      }
      return Z.valueOf(best);
    });
  }
}
