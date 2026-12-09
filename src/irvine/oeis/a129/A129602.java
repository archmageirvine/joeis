package irvine.oeis.a129;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A129602 In the binary expansion of n replace each run of k 0's (or 1's) with 2k-1 0's (or 1's), except in the most significant run where we double the number of 0's (or 1's).
 * @author Gregory Morse
 */
public class A129602 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A129602() {
    super(0, k -> 2 * k, k -> 2 * k - 1, k -> 2 * k - 1);
  }
}
