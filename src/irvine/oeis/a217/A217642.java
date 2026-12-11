package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217642 Number of nX5 arrays of the minimum value of corresponding elements and their horizontal, vertical or antidiagonal neighbors in a random 0..2 nX5 array.
 * @author Gregory Morse
 */
public class A217642 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217642() {
    super(5, 3, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
