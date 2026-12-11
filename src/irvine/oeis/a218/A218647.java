package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218647 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random 0..3 nX4 array.
 * @author Gregory Morse
 */
public class A218647 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218647() {
    super(4, 4, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
