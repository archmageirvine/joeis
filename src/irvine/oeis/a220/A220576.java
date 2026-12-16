package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220576 Equals one maps: number of nX5 binary arrays indicating the locations of corresponding elements equal to exactly one of their horizontal and antidiagonal neighbors in a random 0..1 nX5 array.
 * @author Gregory Morse
 */
public class A220576 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220576() {
    super(5, 2, Directions.HORIZONTAL_ANTIDIAGONAL, 1);
  }
}
