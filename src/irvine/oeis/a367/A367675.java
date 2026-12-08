package irvine.oeis.a367;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A367675 a(n) is the numerator of the probability that a particular one of the A335573(n+1) fixed polyominoes corresponding to the free polyomino with binary code A246521(n+1) appears in the version of the Eden growth model described in A367671 when n square cells have been added.
 * corresponding to the free polyomino with binary code A246521(n+1) appears in the version of the Eden growth model
 * described in A367671 when n square cells have been added.
 * @author Gregory Morse
 */
public class A367675 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A367675() {
    super(Model.SITE, true, true);
  }
}
