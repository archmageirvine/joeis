package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218083 Number of n X 7 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random 0..1 n X 7 array.
 * @author Gregory Morse
 */
public class A218083 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218083() {
    super(7, 2, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
