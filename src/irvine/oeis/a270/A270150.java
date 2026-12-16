package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A270150 T(n,k)=Number of nXk 0..7 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling seven exactly once.
 * @author Gregory Morse
 */
public class A270150 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A270150() {
    super(8, 7, Directions.KING, true);
  }
}
