package irvine.oeis.a368;

import irvine.oeis.SquareTileOrbits;

/**
 * A368143 Number of ways of tiling the n X n torus up to 90-degree rotations of the square by two tiles that are each fixed under 90-degree rotation of the square.
 * @author Gregory Morse
 */
public class A368143 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A368143() {
    super(true, Symmetry.ROTATIONS, Symmetry.ROTATIONS);
  }
}
