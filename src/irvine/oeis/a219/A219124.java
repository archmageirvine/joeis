package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A219124 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..2 nX4 array.
 * @author Gregory Morse
 */
public class A219124 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219124() {
    super(4, 3, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
