package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323367 Lexicographically earliest such sequence a that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = 0 for odd primes, and f(n) = A323366(n) for any other number.
 * @author Gregory Morse
 */
public class A323367 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323367() {
    super(1, new SimpleTransformSequence(1, new A323366(), (n, v) -> n > 2 && Z.valueOf(n).isPrime() ? Z.ZERO : v));
  }
}
