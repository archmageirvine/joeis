package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367526 The number of ways of tiling the n X n grid up to diagonal and antidiagonal reflections by two tiles that are each fixed under both of these reflections.
 * @author Gregory Morse
 */
public class A367526 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367526() {
    super(false, Symmetry.DIAGONALS, Symmetry.DIAGONALS);
  }
}
