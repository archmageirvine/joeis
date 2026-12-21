package irvine.oeis.a367;

import irvine.oeis.SquareTileOrbits;

/**
 * A367536 Number of ways of tiling the n X n torus up to the symmetries of the square by a tile that is fixed under matrix transposition but no other symmetries.
 * @author Gregory Morse
 */
public class A367536 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A367536() {
    super(true, Symmetry.SQUARE, Symmetry.TRANSPOSE);
  }
}
