package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217967 Number of 4Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..2 4Xn array.
 * @author Gregory Morse
 */
public class A217967 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217967() {
    super(4, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
