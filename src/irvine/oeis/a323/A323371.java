package irvine.oeis.a323;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a295.A295886;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323371 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j) where f(n) = A295886(n) for all other numbers, except f(n) = 0 for odd primes.
 * @author Gregory Morse
 */
public class A323371 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323371() {
    super(1, new SimpleTransformSequence(1, new A295886(), (n, x) -> n > 2 && Predicates.PRIME.is(n) ? Z.ZERO : x));
  }
}
