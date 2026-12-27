package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;

/**
 * A308888 Positions of 3's on the spiral defined in A308884.
 * @author Gregory Morse
 */
public class A308888 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308888() {
    super(1, 0, new A308884(), 3);
  }
}
