package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217455 Number of nX6 arrays of the minimum value of corresponding elements and their horizontal and vertical neighbors in a random 0..2 nX6 array.
 * @author Gregory Morse
 */
public class A217455 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217455() {
    super(6, 3, Directions.VERTICAL);
  }
}
