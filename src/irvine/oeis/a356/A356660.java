package irvine.oeis.a356;

import irvine.oeis.partition.RepeatedDivisorSumSequence;

/**
 * A356660 Numbers k that can be written as the sum of 10 divisors of k (not necessarily distinct).
 * @author Gregory Morse
 */
public class A356660 extends RepeatedDivisorSumSequence {

  /** Construct the sequence. */
  public A356660() {
    super(10);
  }
}
