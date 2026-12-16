package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A221037 Majority value maps: number of 3Xn binary arrays indicating the locations of corresponding elements equal to at least half of their horizontal and antidiagonal neighbors in a random 0..2 3Xn array.
 * @author Gregory Morse
 */
public class A221037 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A221037() {
    super(3, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL, -1);
  }
}
