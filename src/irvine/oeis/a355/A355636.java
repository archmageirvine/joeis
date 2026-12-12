package irvine.oeis.a355;

import irvine.oeis.GreedyDivisorSums;

/**
 * A355636 a(1) = a(2) = 1; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that has the same number of divisors as the sum a(n-2) + a(n-1) but does not equal the sum.
 * @author Gregory Morse
 */
public class A355636 extends GreedyDivisorSums {

  /** Construct the sequence. */
  public A355636() {
    super(1, true);
  }
}
