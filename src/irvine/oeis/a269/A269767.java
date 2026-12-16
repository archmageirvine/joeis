package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269767 T(n,k)=Number of nXk 0..5 arrays with some element plus some horizontally or vertically adjacent neighbor totalling five exactly once.
 * @author Gregory Morse
 */
public class A269767 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269767() {
    super(6, 5, Directions.VERTICAL, true);
  }
}
