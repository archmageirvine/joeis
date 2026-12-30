package irvine.oeis.a331;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331730 Lexicographically earliest  infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A331595(n) for all other n, except for odd primes p, f(p) = 0.
 * @author Gregory Morse
 */
public class A331730 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A331730() {
    super(1, new SimpleTransformSequence(1, new A331595(), (n, x) -> n > 2 && Predicates.PRIME.is(n) ? Z.ZERO : x));
  }
}
