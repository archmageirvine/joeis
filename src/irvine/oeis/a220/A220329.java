package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220329 Equals two maps: number of 2Xn binary arrays indicating the locations of corresponding elements equal to exactly two of their horizontal and antidiagonal neighbors in a random 0..1 2Xn array.
 * @author Gregory Morse
 */
public class A220329 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220329() {
    super(2, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 2);
  }
}
