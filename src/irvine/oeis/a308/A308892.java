package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;

/**
 * A308892 Positions of 2's on the spiral defined in A308890.
 * @author Gregory Morse
 */
public class A308892 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308892() {
    super(1, 1, new A308890(), 2);
  }
}
