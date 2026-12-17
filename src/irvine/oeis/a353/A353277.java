package irvine.oeis.a353;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a020.A020639;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A353277 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A020639(n), A341353(n)], with f(1) = 1.
 * @author Gregory Morse
 */
public class A353277 extends RestrictedGrowthTransformSequence {

  /**
   * Build the unary factorization code A156552 by skipping runs of absent primes.
   * @param n positive integer
   * @return the code
   */
  public static Z code(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z code = Z.ZERO;
    int ones = 0;
    for (final Z p : fs.toZArray()) {
      // The zeros below these bits count the primes smaller than p.
      final int zeros = Functions.PRIME_PI.i(p) - 1;
      for (int k = 0; k < fs.getExponent(p); ++k) {
        code = code.setBit(zeros + ones++);
      }
    }
    return code;
  }

  /** Construct the sequence. */
  public A353277() {
    super(1, new A020639(), new LambdaSequence(1, n -> n == 1 ? Z.NEG_ONE : Functions.VALUATION.z(code(n), Z.THREE)));
  }
}
