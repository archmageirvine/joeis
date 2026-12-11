package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217636 Number of nX7 arrays of the minimum value of corresponding elements and their horizontal and vertical neighbors in a random 0..1 nX7 array.
 * @author Gregory Morse
 */
public class A217636 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217636() {
    super(7, 2, Directions.VERTICAL);
  }
}
