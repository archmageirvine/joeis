package irvine.oeis.a368;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A368386 a(n) is the numerator of the probability that the free polyomino with binary code A246521(n+1) appears in internal diffusion-limited aggregation on the square lattice.
 * internal diffusion-limited aggregation on the square lattice.
 * @author Gregory Morse
 */
public class A368386 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A368386() {
    super(Model.INTERNAL, false, true);
  }
}
