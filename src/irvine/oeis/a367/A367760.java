package irvine.oeis.a367;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A367760 a(n) is the numerator of the probability that the free polyomino with binary code A246521(n+1) appears in the Eden growth model on the square lattice, when n square cells have been added.
 * the Eden growth model on the square lattice, when n square cells have been added.
 * @author Gregory Morse
 */
public class A367760 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A367760() {
    super(Model.BOND, false, true);
  }
}
