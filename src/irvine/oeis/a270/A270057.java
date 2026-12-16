package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A270057 Number of nX7 0..4 arrays with some element plus some horizontally or vertically adjacent neighbor totalling four exactly once.
 * @author Gregory Morse
 */
public class A270057 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A270057() {
    super(7, 5, 4, Directions.VERTICAL, true);
  }
}
