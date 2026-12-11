package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217453 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal and vertical neighbors in a random 0..2 nX4 array.
 * @author Gregory Morse
 */
public class A217453 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217453() {
    super(4, 3, Directions.VERTICAL);
  }
}
