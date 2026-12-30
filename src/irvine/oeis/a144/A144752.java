package irvine.oeis.a144;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006995;

/**
 * A144752 Positive integers whose binary representation (1) is a palindrome and (2) has a prime number of 0's.
 * @author Gregory Morse
 */
public class A144752 extends FilterSequence {

  /** Construct the sequence. */
  public A144752() {
    super(1, new A006995(), t -> Predicates.PRIME.is(t.bitLength() - t.bitCount()));
  }
}
