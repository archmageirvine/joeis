package irvine.oeis.a357;

import irvine.oeis.FilterPositionSequence;

/**
 * A357635 Numbers k such that the half-alternating sum of the partition having Heinz number k is 1.
 * @author Gregory Morse
 */
public class A357635 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A357635() {
    super(1, 1, new A357633(), k -> k.isOne());
  }
}
