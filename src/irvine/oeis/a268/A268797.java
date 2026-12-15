package irvine.oeis.a268;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A268797
 * @author Gregory Morse
 */
public class A268797 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A268797() {
    super(7, 3, 2, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
