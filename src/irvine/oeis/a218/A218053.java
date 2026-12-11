package irvine.oeis.a218;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A218053 Number of nX5 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random 0..3 nX5 array.
 * @author Gregory Morse
 */
public class A218053 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A218053() {
    super(5, 4, Directions.KING);
  }
}
