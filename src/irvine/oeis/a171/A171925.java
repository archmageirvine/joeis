package irvine.oeis.a171;

import irvine.oeis.FilterPositionSequence;

/**
 * A171925 Positions of 2's in A171922.
 * @author Gregory Morse
 */
public class A171925 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A171925() {
    super(1, 1, new A171922(), 2);
  }
}
