package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367533 The number of ways of tiling the n X n torus up to the symmetries of the square by a tile that is fixed under both horizontal and vertical reflection, but not diagonal reflection.
 * @author Gregory Morse
 */
public class A367533 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367533() {
    super(true, Symmetry.SQUARE, Symmetry.AXES);
  }
}
