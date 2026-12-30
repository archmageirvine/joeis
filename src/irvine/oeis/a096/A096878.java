package irvine.oeis.a096;

import irvine.oeis.DifferenceSequence;

/**
 * A096878 Primes arising in A096134 (as absolute first differences).
 * @author Gregory Morse
 */
public class A096878 extends DifferenceSequence {

  /** Construct the sequence. */
  public A096878() {
    super(1, new A096134(), true);
  }
}
