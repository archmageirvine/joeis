package irvine.oeis.a368;

import irvine.oeis.SquareTileOrbits;

/**
 * A368139 Number of ways of tiling the n X n torus up to diagonal and antidiagonal reflection of the square by two tiles that are each fixed under both diagonal and antidiagonal reflection.
 * @author Gregory Morse
 */
public class A368139 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A368139() {
    super(true, Symmetry.DIAGONALS, Symmetry.DIAGONALS);
  }
}
