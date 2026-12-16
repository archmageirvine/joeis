package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269829 T(n,k)=Number of nXk 0..4 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling four exactly once.
 * @author Gregory Morse
 */
public class A269829 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269829() {
    super(5, 4, Directions.KING, true);
  }
}
