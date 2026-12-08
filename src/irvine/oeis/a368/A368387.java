package irvine.oeis.a368;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A368387 a(n) is the denominator of the probability that the free polyomino with binary code A246521(n+1) appears in internal diffusion-limited aggregation on the square lattice.
 * in internal diffusion-limited aggregation on the square lattice.
 * @author Gregory Morse
 */
public class A368387 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A368387() {
    super(Model.INTERNAL, false, false);
  }
}
