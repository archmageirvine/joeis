package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269205 Number of 5 X n 0..3 arrays with some element plus some horizontally, diagonally or antidiagonally adjacent neighbor totalling three no more than once.
 * @author Gregory Morse
 */
public class A269205 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269205() {
    super(5, 4, 3, Directions.VERTICAL_BOTH_DIAGONALS, false);
  }
}
