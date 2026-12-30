package irvine.oeis.a383;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A383311 Number of ways to choose a set multipartition (multiset of sets) of a factorization of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A383311 extends A383310 {

  /** Construct the sequence. */
  public A383311() {
    super(new RestrictedFactorizationSequence(d -> Predicates.SQUARE_FREE.is(d), false));
  }
}
