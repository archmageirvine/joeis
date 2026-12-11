package irvine.oeis.a219;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A219131 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal, diagonal or antidiagonal neighbors in a random 0..2 4Xn array.
 * @author Gregory Morse
 */
public class A219131 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A219131() {
    super(4, 3, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
