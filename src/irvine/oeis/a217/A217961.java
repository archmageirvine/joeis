package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217961 Number of nX5 arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..2 nX5 array.
 * @author Gregory Morse
 */
public class A217961 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217961() {
    super(5, 3, Directions.HORIZONTAL_ANTIDIAGONAL);
  }
}
