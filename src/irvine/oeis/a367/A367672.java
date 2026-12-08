package irvine.oeis.a367;

import irvine.oeis.PolyominoGrowthSequence;

/**
 * A367672 a(n) is the denominator of the probability that the free polyomino with binary code A246521(n+1) appears in the version of the Eden growth model described in A367671 when n square cells have been added.
 * in the version of the Eden growth model described in A367671 when n square cells have been added.
 * @author Gregory Morse
 */
public class A367672 extends PolyominoGrowthSequence {

  /** Construct the sequence. */
  public A367672() {
    super(Model.SITE, false, false);
  }
}
