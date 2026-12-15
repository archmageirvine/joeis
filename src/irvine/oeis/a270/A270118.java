package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A270118
 * @author Gregory Morse
 */
public class A270118 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A270118() {
    super(8, 7, Directions.VERTICAL, true);
  }
}
