package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A270118 T(n,k)=Number of nXk 0..7 arrays with some element plus some horizontally or vertically adjacent neighbor totalling seven exactly once.
 * @author Gregory Morse
 */
public class A270118 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A270118() {
    super(8, 7, Directions.VERTICAL, true);
  }
}
