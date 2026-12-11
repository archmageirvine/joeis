package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217452 Number of n X 3 arrays of the minimum value of corresponding elements and their horizontal and vertical neighbors in a random 0..2 n X 3 array.
 * @author Gregory Morse
 */
public class A217452 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217452() {
    super(3, 3, Directions.VERTICAL);
  }
}
