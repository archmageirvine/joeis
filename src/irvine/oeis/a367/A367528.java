package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367528 The number of ways of tiling the n X n grid up to diagonal and antidiagonal reflections by a tile that is fixed under 180-degree rotations but is not fixed under either reflection.
 * @author Gregory Morse
 */
public class A367528 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367528() {
    super(false, Symmetry.DIAGONALS, Symmetry.HALF_TURN);
  }
}
