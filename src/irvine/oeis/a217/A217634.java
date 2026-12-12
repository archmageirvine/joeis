package irvine.oeis.a217;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LocalMinimumImageSequence;

/**
 * A217634 Number of nX5 arrays of the minimum value of corresponding elements and their horizontal and vertical neighbors in a random 0..1 nX5 array.
 * @author Gregory Morse
 */
public class A217634 extends LocalMinimumImageSequence {

  /** Construct the sequence. */
  public A217634() {
    super(5, 2, Directions.VERTICAL);
  }
}
