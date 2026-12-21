package irvine.oeis.a368;

import irvine.oeis.SquareTileOrbits;

/**
 * A368140 Number of ways of tiling the n X n torus up to diagonal and antidiagonal reflection of the square by a tile that is fixed under only diagonal reflection.
 * @author Gregory Morse
 */
public class A368140 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A368140() {
    super(true, Symmetry.DIAGONALS, Symmetry.TRANSPOSE);
  }
}
