package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A242950 Number of ordered ways to write n = k + m with k &gt; 1 and m &gt; 1 such that the least nonnegative residue of prime(k) modulo k is a square and the least nonnegative residue of prime(m) modulo m is a prime.
 * @author Gregory Morse
 */
public class A242950 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A242950() {
    super(1, k -> k > 1 && Predicates.SQUARE.is(Functions.PRIME.l(k) % k),
      m -> m > 1 && Predicates.PRIME.is(Functions.PRIME.l(m) % m));
  }
}
