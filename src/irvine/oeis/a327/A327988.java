package irvine.oeis.a327;

import irvine.oeis.FilterPositionSequence;

/**
 * A327988 The zeros of A327987.
 * @author Gregory Morse
 */
public class A327988 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A327988() {
    super(1, 0, new A327987(), 0);
  }
}
