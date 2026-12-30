package irvine.oeis.a144;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006995;

/**
 * A144753 Positive integers whose binary representation is a palindrome and has a prime number of 1's.
 * @author Gregory Morse
 */
public class A144753 extends FilterSequence {

  /** Construct the sequence. */
  public A144753() {
    super(1, new A006995(), t -> Predicates.PRIME.is(t.bitCount()));
  }
}
