package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A270057
 * @author Gregory Morse
 */
public class A270057 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A270057() {
    super(7, 5, 4, Directions.VERTICAL, true);
  }
}
