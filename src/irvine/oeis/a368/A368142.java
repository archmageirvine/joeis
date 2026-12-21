package irvine.oeis.a368;

import irvine.oeis.SquareTileOrbits;

/**
 * A368142 Number of ways of tiling the n X n torus up to diagonal and antidiagonal reflection of the square by an asymmetric tile.
 * @author Gregory Morse
 */
public class A368142 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A368142() {
    super(true, Symmetry.DIAGONALS, Symmetry.IDENTITY);
  }
}
