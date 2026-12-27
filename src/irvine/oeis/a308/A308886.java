package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;

/**
 * A308886 Positions of 1's on the spiral defined in A308884.
 * @author Gregory Morse
 */
public class A308886 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308886() {
    super(1, 0, new A308884(), 1);
  }
}
