package irvine.oeis.a348;

import irvine.oeis.base.BinaryRunLengthSequence;

/**
 * A348710 In the binary expansion of n, decrease the length of each run of 1-bits by one.
 * @author Gregory Morse
 */
public class A348710 extends BinaryRunLengthSequence {

  /** Construct the sequence. */
  public A348710() {
    super(0, null, k -> k - 1, k -> k);
  }
}
