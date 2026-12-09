package irvine.oeis.a175;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A175048 Write n in binary, then increase each run of 1's by one 1. a(n) is the decimal equivalent of the result.
 * @author Gregory Morse
 */
public class A175048 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A175048() {
    super(1, null, k -> k + 1, k -> k);
  }
}
