package irvine.oeis.a367;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A367994 a(n) is the numerator of the probability that the free polyomino with binary code A246521(n+1) appears as the image of a simple random walk on the square lattice.
 * the image of a simple random walk on the square lattice.
 * @author Gregory Morse
 */
public class A367994 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A367994() {
    super(Model.WALK, false, true);
  }
}
