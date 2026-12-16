package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269214 T(n,k)=Number of nXk 0..3 arrays with some element plus some horizontally, diagonally or antidiagonally adjacent neighbor totalling three exactly once.
 * @author Gregory Morse
 */
public class A269214 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269214() {
    super(4, 3, Directions.DIAGONAL_ANTIDIAGONAL, true);
  }
}
