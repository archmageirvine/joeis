package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A219126 Number of nX6 arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..2 nX6 array.
 * @author Gregory Morse
 */
public class A219126 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219126() {
    super(6, 3, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
