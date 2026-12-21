package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367530 The number of ways of tiling the n X n torus up to matrix transposition by a tile that is asymmetric with respect to matrix transposition.
 * @author Gregory Morse
 */
public class A367530 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367530() {
    super(true, Symmetry.TRANSPOSE, Symmetry.IDENTITY);
  }
}
