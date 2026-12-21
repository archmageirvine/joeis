package irvine.oeis.a345;

import irvine.oeis.PrimeFactorWords;

/**
 * A345164 Number of alternating permutations of the multiset of prime factors of n.
 * @author Gregory Morse
 */
public class A345164 extends PrimeFactorWords {

  /** Construct the sequence. */
  public A345164() {
    super(1, w -> alternating(w, true));
  }
}
