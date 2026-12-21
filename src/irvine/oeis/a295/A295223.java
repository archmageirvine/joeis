package irvine.oeis.a295;

import irvine.oeis.SquareTileOrbits;

/**
 * A295223 Number of tilings of the n X n torus, using diagonal lines to connect the gridpoints.
 * @author Gregory Morse
 */
public class A295223 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A295223() {
    super(true, Symmetry.SQUARE, Symmetry.DIAGONALS);
  }
}
