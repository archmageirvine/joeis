package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367524 The number of ways of tiling the n X n grid up to the symmetries of the square by a tile that is fixed under horizontal reflection, but no other symmetries of the square.
 * @author Gregory Morse
 */
public class A367524 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367524() {
    super(false, Symmetry.SQUARE, Symmetry.AXIS);
  }
}
