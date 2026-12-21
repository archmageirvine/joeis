package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367527 The number of ways of tiling the n X n grid up to diagonal and antidiagonal reflections by a tile that is fixed under diagonal reflection, but not antidiagonal reflection.
 * @author Gregory Morse
 */
public class A367527 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367527() {
    super(false, Symmetry.DIAGONALS, Symmetry.TRANSPOSE);
  }
}
