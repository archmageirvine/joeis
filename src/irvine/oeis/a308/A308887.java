package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;

/**
 * A308887 Positions of 2's on the spiral defined in A308884.
 * @author Gregory Morse
 */
public class A308887 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308887() {
    super(1, 0, new A308884(), 2);
  }
}
