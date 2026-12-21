package irvine.oeis.a325;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a000.A000203;
import irvine.oeis.a009.A009194;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325384 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j) where f(n) = [A000203(n), A009194(n)] for all other numbers, except f(p) = 0 for odd primes.
 * @author Gregory Morse
 */
public class A325384 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A325384() {
    super(1, new SimpleTransformSequence(1, new RestrictedGrowthTransformSequence(1, new A000203(), new A009194()), (n, t) -> n > 2 && Predicates.PRIME.is(n) ? Z.ZERO : t));
  }
}
