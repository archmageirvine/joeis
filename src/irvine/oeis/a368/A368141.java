package irvine.oeis.a368;

import irvine.oeis.SquareTileOrbits;

/**
 * A368141 Number of ways of tiling the n X n torus up to diagonal and antidiagonal reflections of the square by a tile that is fixed under only 180-degree rotations.
 * @author Gregory Morse
 */
public class A368141 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A368141() {
    super(true, Symmetry.DIAGONALS, Symmetry.HALF_TURN);
  }
}
