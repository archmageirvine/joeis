package irvine.oeis.a368;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A368001 a(n) is the denominator of the probability that a particular one of the A335573(n+1) fixed polyominoes corresponding to the free polyomino with binary code A246521(n+1) appears as the image of a simple random walk on the square lattice.
 * corresponding to the free polyomino with binary code A246521(n+1) appears as the image of a simple random walk on
 * the square lattice.
 * @author Gregory Morse
 */
public class A368001 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A368001() {
    super(Model.WALK, true, false);
  }
}
