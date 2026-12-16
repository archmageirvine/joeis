package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269143 T(n,k)=Number of nXk 0..3 arrays with some element plus some horizontally, antidiagonally or vertically adjacent neighbor totalling three no more than once.
 * @author Gregory Morse
 */
public class A269143 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269143() {
    super(4, 3, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
