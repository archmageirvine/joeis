package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220965 Equals one maps: number of nX3 binary arrays indicating the locations of corresponding elements equal to exactly one of their king-move neighbors in a random 0..2 nX3 array.
 * @author Gregory Morse
 */
public class A220965 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220965() {
    super(3, 3, Directions.KING, 1);
  }
}
