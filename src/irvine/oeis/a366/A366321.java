package irvine.oeis.a366;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A366321 Numbers m whose prime indices have even sum k such that k/2 is not a prime index of m.
 * @author Gregory Morse
 */
public class A366321 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A366321() {
    super(true, p -> (sum(p) & 1) == 0 && !contains(p, sum(p) / 2));
    setOffset(0);
  }
}
