package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218896 Number of nX7 arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..1 nX7 array.
 * @author Gregory Morse
 */
public class A218896 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218896() {
    super(7, 2, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
