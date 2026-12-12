package irvine.oeis.a112;

import irvine.oeis.FilterPositionSequence;

/**
 * A112054 Indices where A112053 is not zero.
 * @author Gregory Morse
 */
public class A112054 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112054() {
    super(1, new A112053(), NONZERO);
  }
}
