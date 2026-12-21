package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367525 The number of ways of tiling the n X n grid up to the symmetries of the square by a tile that is not fixed under any of the symmetries of the square.
 * @author Gregory Morse
 */
public class A367525 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367525() {
    super(false, Symmetry.SQUARE, Symmetry.IDENTITY);
  }
}
