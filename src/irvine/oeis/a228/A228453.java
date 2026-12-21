package irvine.oeis.a228;

import irvine.oeis.OddAdjacentDivisorDifference;

/**
 * A228453 Numbers k such that tau(k+1) - tau(k) = 5, where tau(k) = the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A228453 extends OddAdjacentDivisorDifference {

  /** Construct the sequence. */
  public A228453() {
    super(5);
  }
}
