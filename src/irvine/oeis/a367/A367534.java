package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367534 The number of ways of tiling the n X n torus up to the symmetries of the square by a tile that is fixed under 90-degree rotation but not reflection.
 * @author Gregory Morse
 */
public class A367534 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367534() {
    super(true, Symmetry.SQUARE, Symmetry.ROTATIONS);
  }
}
