package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269201 T(n,k)=Number of nXk 0..3 arrays with some element plus some horizontally, diagonally or antidiagonally adjacent neighbor totalling three no more than once.
 * @author Gregory Morse
 */
public class A269201 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269201() {
    super(4, 3, Directions.DIAGONAL_ANTIDIAGONAL, false);
  }
}
