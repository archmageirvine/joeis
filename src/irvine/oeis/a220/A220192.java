package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220192 Majority value maps: number of n X 3 binary arrays indicating the locations of corresponding elements equal to at least half of their king-move neighbors in a random 0..2 n X 3 array.
 * @author Gregory Morse
 */
public class A220192 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220192() {
    super(3, 3, Directions.KING, -1);
  }
}
