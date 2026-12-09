package irvine.oeis.a175;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A175047 Write n in binary, then increase each run of 0's by one 0. a(n) is the decimal equivalent of the result.
 * @author Gregory Morse
 */
public class A175047 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A175047() {
    super(1, null, k -> k, k -> k + 1);
  }
}
