package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269186
 * @author Gregory Morse
 */
public class A269186 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269186() {
    super(4, 3, Directions.KING, true);
  }
}
