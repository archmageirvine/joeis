package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A219130 Number of 3Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..2 3Xn array.
 * @author Gregory Morse
 */
public class A219130 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219130() {
    super(3, 3, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
