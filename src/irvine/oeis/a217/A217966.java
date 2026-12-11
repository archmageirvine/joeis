package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217966 Number of 3Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..2 3Xn array.
 * @author Gregory Morse
 */
public class A217966 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217966() {
    super(3, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
