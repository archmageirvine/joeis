package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220581 Equals one maps: number of 3Xn binary arrays indicating the locations of corresponding elements equal to exactly one of their horizontal and antidiagonal neighbors in a random 0..1 3Xn array.
 * @author Gregory Morse
 */
public class A220581 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220581() {
    super(3, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, 1);
  }
}
