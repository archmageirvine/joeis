package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A220758 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..3 nX4 array.
 * @author Gregory Morse
 */
public class A220758 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A220758() {
    super(4, 4, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
