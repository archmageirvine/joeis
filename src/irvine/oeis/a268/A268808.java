package irvine.oeis.a268;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A268808
 * @author Gregory Morse
 */
public class A268808 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A268808() {
    super(7, 3, 2, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
