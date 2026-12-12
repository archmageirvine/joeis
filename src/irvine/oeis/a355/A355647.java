package irvine.oeis.a355;

import irvine.oeis.GreedyDivisorSums;

/**
 * A355647 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that has the same number of divisors as the sum a(n-2) + a(n-1).
 * @author Gregory Morse
 */
public class A355647 extends GreedyDivisorSums {

  /** Construct the sequence. */
  public A355647() {
    super(2, false);
  }
}
