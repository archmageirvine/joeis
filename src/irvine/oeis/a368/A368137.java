package irvine.oeis.a368;

import irvine.oeis.SquareTileOrbits;

/**
 * A368137 Number of ways of tiling the n X n torus up to the symmetries of the square by a tile that is fixed under 180-degree rotation.
 * @author Gregory Morse
 */
public class A368137 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A368137() {
    super(true, Symmetry.SQUARE, Symmetry.HALF_TURN);
  }
}
