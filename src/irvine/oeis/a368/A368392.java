package irvine.oeis.a368;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A368392 a(n) is the numerator of the probability that a particular one of the A335573(n+1) fixed polyominoes corresponding to the free polyomino with binary code A246521(n+1) appears in internal diffusion-limited aggregation on the square lattice.
 * corresponding to the free polyomino with binary code A246521(n+1) appears in internal diffusion-limited
 * aggregation on the square lattice.
 * @author Gregory Morse
 */
public class A368392 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A368392() {
    super(Model.INTERNAL, true, true);
  }
}
