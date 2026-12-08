package irvine.oeis.a393;

import irvine.oeis.HyperbolicPolyominoSequence;

/**
 * A393723 Number of free polyominoes in the {4,7} tessellation of the hyperbolic plane.
 * @author Gregory Morse
 */
public class A393723 extends HyperbolicPolyominoSequence {

  /** Construct the sequence. */
  public A393723() {
    super(1, 4, 7, false);
  }
}
