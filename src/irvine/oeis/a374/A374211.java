package irvine.oeis.a374;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a373.A373982;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A374211 Lexicographically earliest infinite sequence such that for all i, j &gt;= 1, a(i) = a(j) =&gt; f(i) = f(j), with f(1) = 1, and for n &gt; 1, f(n) = [A278226(A328768(n)), A374212(n), A374213(n)], where A328768 is the first primorial based variant of the arithmetic derivative, and A374212 and A374213 are its 2- and 3-adic valuations.
 * @author Gregory Morse
 */
public class A374211 extends RestrictedGrowthTransformSequence {

  private static final A374032.Derivative DERIVATIVE = new A374032.Derivative();
  private static final Fast PRIME = new Fast();

  private static Z valuation(final long n, final Z p) {
    // At primes n > 3 the derivative is the product of all smaller primes.
    return n > 3 && PRIME.isPrime(n) ? Z.ONE : Functions.VALUATION.z(DERIVATIVE.a(n), p);
  }

  /** Construct the sequence. */
  public A374211() {
    super(1, new A373982().skip(1),
      new LambdaSequence(2, n -> valuation(n, Z.TWO)).prepend(-1),
      new LambdaSequence(2, n -> valuation(n, Z.THREE)).prepend(-1));
  }
}
