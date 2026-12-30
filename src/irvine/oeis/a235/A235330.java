package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A235330 Number of ways to write 2*n = p + q with p, q, prime(p) - p + 1 and prime(q) + q + 1 all prime.
 * @author Gregory Morse
 */
public class A235330 extends AffineSubsequence {

  /** Construct the sequence. */
  public A235330() {
    super(1, new RestrictedPairSumSequence(1,
      p -> Predicates.PRIME.is(p) && Predicates.PRIME.is(Functions.PRIME.l(p) - p + 1),
      q -> Predicates.PRIME.is(q) && Predicates.PRIME.is(Functions.PRIME.l(q) + q + 1)), 2, 0);
  }
}
