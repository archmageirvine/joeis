package irvine.oeis.a367;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A367671 a(n) is the numerator of the probability that the free polyomino with binary code A246521(n+1) appears in a version of the Eden growth model on the square lattice, when n square cells have been added.
 * a version of the Eden growth model on the square lattice, when n square cells have been added.
 * @author Gregory Morse
 */
public class A367671 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A367671() {
    super(Model.SITE, false, true);
  }
}
