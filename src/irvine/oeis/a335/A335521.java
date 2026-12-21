package irvine.oeis.a335;

import irvine.oeis.PrimeFactorWords;

/**
 * A335521 Number of (1,2,3)-avoiding permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A335521 extends PrimeFactorWords {

  /** Construct the sequence. */
  public A335521() {
    super(1, w -> !increasingTriple(w));
  }
}
