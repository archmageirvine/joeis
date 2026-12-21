package irvine.oeis.a368;

import irvine.oeis.SquareTileOrbits;

/**
 * A368138 Number of ways of tiling the n X n torus up to the symmetries of the square by an asymmetric tile.
 * @author Gregory Morse
 */
public class A368138 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A368138() {
    super(true, Symmetry.SQUARE, Symmetry.IDENTITY);
  }
}
