package irvine.oeis.a366;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A366319 Numbers k such that the sum of prime indices of k is not twice the maximum prime index of k, meaning A056239(k) != 2 * A061395(k).
 * @author Gregory Morse
 */
public class A366319 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A366319() {
    super(true, p -> sum(p) != 2L * p[0]);
  }
}
