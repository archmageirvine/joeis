package irvine.oeis.a129;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A129603 Replace in the binary expansion of n each run of k 0's (or 1's) with 2k-1 0's (or 1's).
 * @author Gregory Morse
 */
public class A129603 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A129603() {
    super(0, null, k -> 2 * k - 1, k -> 2 * k - 1);
  }
}
