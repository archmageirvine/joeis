package irvine.oeis.a357;

import irvine.oeis.FilterPositionSequence;

/**
 * A357636 Numbers k such that the skew-alternating sum of the partition having Heinz number k is 0.
 * @author Gregory Morse
 */
public class A357636 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A357636() {
    super(1, 1, new A357634(), k -> k.isZero());
  }
}
