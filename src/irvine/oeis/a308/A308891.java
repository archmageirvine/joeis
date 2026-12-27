package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;

/**
 * A308891 Positions of 1's on the spiral defined in A308890.
 * @author Gregory Morse
 */
public class A308891 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308891() {
    super(1, 1, new A308890(), 1);
  }
}
