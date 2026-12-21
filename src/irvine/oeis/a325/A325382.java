package irvine.oeis.a325;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a048.A048250;
import irvine.oeis.a126.A126795;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325382 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j) where f(n) = [A048250(n), A126795(n)] for all other numbers, except f(p) = -(p mod 2) for primes.
 * @author Gregory Morse
 */
public class A325382 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A325382() {
    super(1, new SimpleTransformSequence(1, new RestrictedGrowthTransformSequence(1, new A048250(), new A126795()), (n, t) -> n == 2 ? Z.NEG_ONE : Predicates.PRIME.is(n) ? Z.ZERO : t));
  }
}
