package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269152
 * @author Gregory Morse
 */
public class A269152 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269152() {
    super(4, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
