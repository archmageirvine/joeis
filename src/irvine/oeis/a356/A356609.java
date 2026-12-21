package irvine.oeis.a356;

import irvine.oeis.partition.RepeatedDivisorSumSequence;

/**
 * A356609 Numbers k that can be written as the sum of 6 divisors of k (not necessarily distinct).
 * @author Gregory Morse
 */
public class A356609 extends RepeatedDivisorSumSequence {

  /** Construct the sequence. */
  public A356609() {
    super(6);
  }
}
