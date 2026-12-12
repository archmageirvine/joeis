package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218082 Number of nX6 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random 0..1 nX6 array.
 * @author Gregory Morse
 */
public class A218082 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218082() {
    super(6, 2, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
