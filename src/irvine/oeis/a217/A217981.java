package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217981 Number of nX7 arrays of the minimum value of corresponding elements and their horizontal, vertical, diagonal or antidiagonal neighbors in a random 0..1 nX7 array.
 * @author Gregory Morse
 */
public class A217981 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217981() {
    super(7, 2, Directions.KING);
  }
}
