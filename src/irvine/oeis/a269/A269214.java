package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269214
 * @author Gregory Morse
 */
public class A269214 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269214() {
    super(4, 3, Directions.DIAGONAL_ANTIDIAGONAL, true);
  }
}
