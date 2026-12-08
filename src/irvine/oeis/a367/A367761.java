package irvine.oeis.a367;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A367761 a(n) is the denominator of the probability that the free polyomino with binary code A246521(n+1) appears in the Eden growth model on the square lattice, when n square cells have been added.
 * in the Eden growth model on the square lattice, when n square cells have been added.
 * @author Gregory Morse
 */
public class A367761 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A367761() {
    super(Model.BOND, false, false);
  }
}
