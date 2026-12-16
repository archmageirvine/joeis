package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269888 T(n,k)=Number of nXk 0..5 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling five exactly once.
 * @author Gregory Morse
 */
public class A269888 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269888() {
    super(6, 5, Directions.KING, true);
  }
}
