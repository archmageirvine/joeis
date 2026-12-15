package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269201
 * @author Gregory Morse
 */
public class A269201 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269201() {
    super(4, 3, Directions.DIAGONAL_ANTIDIAGONAL, false);
  }
}
