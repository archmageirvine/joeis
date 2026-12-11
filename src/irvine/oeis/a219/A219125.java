package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A219125 Number of nX5 arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..2 nX5 array.
 * @author Gregory Morse
 */
public class A219125 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219125() {
    super(5, 3, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
