package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;

/**
 * A308894 Positions of 4's on the spiral defined in A308890.
 * @author Gregory Morse
 */
public class A308894 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308894() {
    super(1, 1, new A308890(), 4);
  }
}
