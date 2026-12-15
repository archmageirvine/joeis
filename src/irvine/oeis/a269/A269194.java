package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269194
 * @author Gregory Morse
 */
public class A269194 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269194() {
    super(4, 3, Directions.KING, false);
  }
}
