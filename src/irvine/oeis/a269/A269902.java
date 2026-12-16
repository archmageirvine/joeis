package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269902 T(n,k)=Number of nXk 0..6 arrays with some element plus some horizontally or vertically adjacent neighbor totalling six exactly once.
 * @author Gregory Morse
 */
public class A269902 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269902() {
    super(7, 6, Directions.VERTICAL, true);
  }
}
