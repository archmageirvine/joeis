package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;

/**
 * A308889 Positions of 4's on the spiral defined in A308884.
 * @author Gregory Morse
 */
public class A308889 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308889() {
    super(1, 0, new A308884(), 4);
  }
}
