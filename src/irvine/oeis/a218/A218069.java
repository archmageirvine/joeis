package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218069 Number of 6Xn arrays of the minimum value of corresponding elements and their horizontal or antidiagonal neighbors in a random 0..1 6Xn array.
 * @author Gregory Morse
 */
public class A218069 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218069() {
    super(6, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
