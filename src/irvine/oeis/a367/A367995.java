package irvine.oeis.a367;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A367995 a(n) is the denominator of the probability that the free polyomino with binary code A246521(n+1) appears as the image of a simple random walk on the square lattice.
 * as the image of a simple random walk on the square lattice.
 * @author Gregory Morse
 */
public class A367995 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A367995() {
    super(Model.WALK, false, false);
  }
}
