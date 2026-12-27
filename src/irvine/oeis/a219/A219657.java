package irvine.oeis.a219;

import irvine.oeis.FilterPositionSequence;

/**
 * A219657 Positions of zeros in A219659.
 * @author Gregory Morse
 */
public class A219657 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A219657() {
    super(0, 0, new A219659(), 0);
  }
}
