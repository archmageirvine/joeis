package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220326 Equals two maps: number of nX5 binary arrays indicating the locations of corresponding elements equal to exactly two of their horizontal and antidiagonal neighbors in a random 0..1 nX5 array.
 * @author Gregory Morse
 */
public class A220326 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220326() {
    super(5, 2, Directions.HORIZONTAL_ANTIDIAGONAL, 2);
  }
}
