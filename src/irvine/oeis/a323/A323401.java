package irvine.oeis.a323;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a003.A003557;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323401 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j) where f(n) = [A003557(n), A323363(n)] for all other numbers, except f(n) = 0 for odd primes.
 * @author Gregory Morse
 */
public class A323401 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323401() {
    super(1, new SimpleTransformSequence(1, new RestrictedGrowthTransformSequence(1, new A003557(), new A323363()), (n, t) -> n > 2 && Predicates.PRIME.is(n) ? Z.ZERO : t));
  }
}
