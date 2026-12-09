package irvine.oeis.a175;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A175046 Write n in binary, then increase each run of 0's by one 0, and increase each run of 1's by one 1. a(n) is the decimal equivalent of the result.
 * @author Gregory Morse
 */
public class A175046 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A175046() {
    super(1, null, k -> k + 1, k -> k + 1);
  }
}
