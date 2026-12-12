package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217641 Number of nX4 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random 0..2 nX4 array.
 * @author Gregory Morse
 */
public class A217641 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217641() {
    super(4, 3, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
