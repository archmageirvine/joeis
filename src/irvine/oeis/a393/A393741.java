package irvine.oeis.a393;

import irvine.oeis.HyperbolicPolyominoSequence;

/**
 * A393741 Number of free polyominoes in the {8,5} tessellation of the hyperbolic plane.
 * @author Gregory Morse
 */
public class A393741 extends HyperbolicPolyominoSequence {

  /** Construct the sequence. */
  public A393741() {
    super(1, 8, 5, false);
  }
}
