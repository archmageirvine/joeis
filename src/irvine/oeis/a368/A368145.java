package irvine.oeis.a368;

import irvine.oeis.SquareTileOrbits;

/**
 * A368145 Number of ways of tiling the n X n torus up to 90-degree rotations of the square by an asymmetric tile.
 * @author Gregory Morse
 */
public class A368145 extends SquareTileOrbits {

  /** Construct the sequence. */
  public A368145() {
    super(true, Symmetry.ROTATIONS, Symmetry.IDENTITY);
  }
}
