package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217454 Number of n X 5 arrays of the minimum value of corresponding elements and their horizontal and vertical neighbors in a random 0..2 n X 5 array.
 * @author Gregory Morse
 */
public class A217454 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217454() {
    super(5, 3, Directions.VERTICAL);
  }
}
