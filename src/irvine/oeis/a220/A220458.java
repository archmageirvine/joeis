package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220458 Equals one maps: number of n X 4 binary arrays indicating the locations of corresponding elements equal to exactly one of their horizontal, vertical and antidiagonal neighbors in a random 0..1 n X 4 array.
 * @author Gregory Morse
 */
public class A220458 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220458() {
    super(4, 2, Directions.VERTICAL_ANTIDIAGONAL, 1);
  }
}
