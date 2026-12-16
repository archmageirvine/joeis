package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220974 Equals one maps: number of nX5 binary arrays indicating the locations of corresponding elements equal to exactly one of their king-move neighbors in a random 0..1 nX5 array.
 * @author Gregory Morse
 */
public class A220974 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220974() {
    super(5, 2, Directions.KING, 1);
  }
}
