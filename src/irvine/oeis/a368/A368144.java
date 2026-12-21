package irvine.oeis.a368;

import irvine.oeis.SquareTileOrbits;

/**
 * A368144 Number of ways of tiling the n X n torus up to 90-degree rotations of the square by a tile that is fixed only under 180-degree rotation of the square.
 * @author Gregory Morse
 */
public class A368144 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A368144() {
    super(true, Symmetry.ROTATIONS, Symmetry.HALF_TURN);
  }
}
