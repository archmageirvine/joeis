package irvine.oeis.a355;

import irvine.oeis.partition.RepeatedDivisorSumSequence;

/**
 * A355641 Numbers k that can be written as the sum of 5 divisors of k (not necessarily distinct).
 * @author Gregory Morse
 */
public class A355641 extends RepeatedDivisorSumSequence {

  /** Construct the sequence. */
  public A355641() {
    super(5);
  }
}
