package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;

/**
 * A308895 Positions of 5's on the spiral defined in A308890.
 * @author Gregory Morse
 */
public class A308895 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308895() {
    super(1, 1, new A308890(), 5);
  }
}
