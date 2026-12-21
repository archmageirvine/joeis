package irvine.oeis.a230;

import irvine.oeis.OddAdjacentDivisorDifference;

/**
 * A230653 Numbers k such that tau(k+1) - tau(k) = 3, where tau(k) = the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A230653 extends OddAdjacentDivisorDifference {

  /** Construct the sequence. */
  public A230653() {
    super(3);
  }
}
