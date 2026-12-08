package irvine.oeis.a367;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A367764 a(n) is the numerator of the probability that a particular one of the A335573(n+1) fixed polyominoes corresponding to the free polyomino with binary code A246521(n+1) appears in the Eden growth model on the square lattice (see A367760), when n square cells have been added.
 * corresponding to the free polyomino with binary code A246521(n+1) appears in the Eden growth model on the square
 * lattice (see A367760), when n square cells have been added.
 * @author Gregory Morse
 */
public class A367764 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A367764() {
    super(Model.BOND, true, true);
  }
}
