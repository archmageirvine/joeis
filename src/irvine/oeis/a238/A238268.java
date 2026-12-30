package irvine.oeis.a238;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A238268 The number of unordered ways that n can be written as the sum of two numbers of the form p or 2p, where p is prime.
 * @author Gregory Morse
 */
public class A238268 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A238268() {
    super(4, k -> Predicates.PRIME.is(k) || ((k & 1) == 0 && Predicates.PRIME.is(k / 2)));
  }
}
