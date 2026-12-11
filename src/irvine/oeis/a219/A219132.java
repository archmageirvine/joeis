package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A219132 Number of 5Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..2 5Xn array.
 * @author Gregory Morse
 */
public class A219132 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219132() {
    super(5, 3, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
