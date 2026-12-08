package irvine.oeis.a393;

import irvine.oeis.HyperbolicPolyominoSequence;

/**
 * A393727 Number of free polyominoes in the {5,7} tessellation of the hyperbolic plane.
 * @author Gregory Morse
 */
public class A393727 extends HyperbolicPolyominoSequence {

  /** Construct the sequence. */
  public A393727() {
    super(1, 5, 7, false);
  }
}
