package irvine.oeis.a393;

import irvine.oeis.HyperbolicPolyominoSequence;

/**
 * A393724 Number of free polyominoes in the {4,8} tessellation of the hyperbolic plane.
 * @author Gregory Morse
 */
public class A393724 extends HyperbolicPolyominoSequence {

  /** Construct the sequence. */
  public A393724() {
    super(1, 4, 8, false);
  }
}
