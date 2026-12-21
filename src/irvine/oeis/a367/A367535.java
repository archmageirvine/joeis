package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367535 The number of ways of tiling the n X n torus up to the symmetries of the square by a tile that is fixed under horizontal reflection but no other symmetries of the square.
 * @author Gregory Morse
 */
public class A367535 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367535() {
    super(true, Symmetry.SQUARE, Symmetry.AXIS);
  }
}
