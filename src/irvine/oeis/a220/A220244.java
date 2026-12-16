package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220244 Equals two maps: number of nX3 binary arrays indicating the locations of corresponding elements equal to exactly two of their king-move neighbors in a random 0..1 nX3 array.
 * @author Gregory Morse
 */
public class A220244 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220244() {
    super(3, 2, Directions.KING, 2);
  }
}
