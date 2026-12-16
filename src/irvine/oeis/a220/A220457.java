package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220457 Equals one maps: number of n X 3 binary arrays indicating the locations of corresponding elements equal to exactly one of their horizontal, vertical and antidiagonal neighbors in a random 0..1 n X 3 array.
 * @author Gregory Morse
 */
public class A220457 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220457() {
    super(3, 2, Directions.VERTICAL_ANTIDIAGONAL, 1);
  }
}
