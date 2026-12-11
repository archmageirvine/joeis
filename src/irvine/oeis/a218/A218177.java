package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218177 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal and vertical neighbors in a random 0..3 nX4 array.
 * @author Gregory Morse
 */
public class A218177 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218177() {
    super(4, 4, Directions.VERTICAL);
  }
}
