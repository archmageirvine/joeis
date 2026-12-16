package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220275 Equals two maps: number of nX2 binary arrays indicating the locations of corresponding elements equal to exactly two of their horizontal, vertical and antidiagonal neighbors in a random 0..1 nX2 array.
 * @author Gregory Morse
 */
public class A220275 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220275() {
    super(2, 2, Directions.VERTICAL_ANTIDIAGONAL, 2);
  }
}
