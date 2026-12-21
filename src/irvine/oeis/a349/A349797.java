package irvine.oeis.a349;

import irvine.oeis.PrimeFactorWords;

/**
 * A349797 Number of non-weakly alternating permutations of the multiset of prime factors of n.
 * @author Gregory Morse
 */
public class A349797 extends PrimeFactorWords {

  /** Construct the sequence. */
  public A349797() {
    super(1, w -> !alternating(w, false));
  }
}
