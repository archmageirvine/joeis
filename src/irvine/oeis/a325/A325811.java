package irvine.oeis.a325;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a034.A034460;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325811 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j) where f(n) = [A034460(n), A325814(n)] for all other numbers, except f(p) = -1 for odd primes.
 * @author Gregory Morse
 */
public class A325811 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A325811() {
    super(1, new SimpleTransformSequence(1, new RestrictedGrowthTransformSequence(1, new A034460(), new A325814()), (n, t) -> n > 2 && Predicates.PRIME.is(n) ? Z.ZERO : t));
  }
}
