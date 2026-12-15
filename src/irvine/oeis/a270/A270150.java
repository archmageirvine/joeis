package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A270150
 * @author Gregory Morse
 */
public class A270150 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A270150() {
    super(8, 7, Directions.KING, true);
  }
}
