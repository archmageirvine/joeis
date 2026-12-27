package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;

/**
 * A308885 Positions of 0's on the spiral defined in A308884.
 * @author Gregory Morse
 */
public class A308885 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308885() {
    super(1, 0, new A308884(), 0);
  }
}
