package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a225.A225546;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A331301 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = min(n, A225546(n)) for all other n, except for odd primes p, f(p) = 0.
 * @author Gregory Morse
 */
public class A331301 extends RestrictedGrowthTransformSequence {

  private static final A225546 FLIP = new A225546();

  private static Z key(final long n) {
    final Z v = Z.valueOf(n);
    if (n > 2 && v.isPrime()) {
      return Z.ZERO;
    }
    // A prime factor of index i >= 7 contributes at least 2^(2^(i-1)) >= 2^64 to the flip.
    return Functions.GPF.l(n) >= 17 ? v : v.min(FLIP.a(n));
  }

  /** Construct the sequence. */
  public A331301() {
    super(1, new LambdaSequence(1, A331301::key));
  }
}
