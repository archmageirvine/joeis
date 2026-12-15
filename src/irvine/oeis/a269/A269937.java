package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269937
 * @author Gregory Morse
 */
public class A269937 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269937() {
    super(7, 6, Directions.KING, true);
  }
}
