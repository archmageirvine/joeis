package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367523 The number of ways of tiling the n X n grid up to the symmetries of the square by a tile that is fixed under 90-degree rotations, but not reflections.
 * @author Gregory Morse
 */
public class A367523 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367523() {
    super(false, Symmetry.SQUARE, Symmetry.ROTATIONS);
  }
}
