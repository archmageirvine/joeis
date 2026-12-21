package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367522 The number of ways of tiling the n X n grid up to the symmetries of the square by a tile that is fixed under both horizontal and vertical reflection, but not diagonal reflection.
 * @author Gregory Morse
 */
public class A367522 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367522() {
    super(false, Symmetry.SQUARE, Symmetry.AXES);
  }
}
