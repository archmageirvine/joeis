package irvine.oeis.a091;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A091813 Number of positive squarefree integers k&lt;=n satisfying gcd_*(k,n)=1, where gcd_*(k,n) is the greatest divisor of k that is also a unitary divisor of n.
 * @author Gregory Morse
 */
public class A091813 extends LambdaSequence {

  /** Construct the sequence. */
  public A091813() {
    super(1, n -> {
      // Only primes of exponent one in n can divide a squarefree k unitarily in n.
      final FactorSequence fs = Jaguar.factor(n);
      long m = 1;
      for (final Z p : fs.toZArray()) {
        if (fs.getExponent(p) == 1) {
          m *= p.longValue();
        }
      }
      long cnt = 0;
      for (long k = 1; k <= n; ++k) {
        if (Functions.GCD.l(m, k) == 1 && Functions.MOBIUS.i(k) != 0) {
          ++cnt;
        }
      }
      return Z.valueOf(cnt);
    });
  }
}
