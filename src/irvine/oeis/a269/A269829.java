package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269829
 * @author Gregory Morse
 */
public class A269829 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269829() {
    super(5, 4, Directions.KING, true);
  }
}
