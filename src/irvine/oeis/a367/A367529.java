package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367529 The number of ways of tiling the n X n grid up to diagonal and antidiagonal reflections by a tile that is not fixed under any of these symmetries.
 * @author Gregory Morse
 */
public class A367529 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367529() {
    super(false, Symmetry.DIAGONALS, Symmetry.IDENTITY);
  }
}
