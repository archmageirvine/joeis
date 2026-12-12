package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A220176 Sum of neighbor maps: number of nX5 binary arrays indicating the locations of corresponding elements equal to the sum mod 3 of their horizontal, vertical and antidiagonal neighbors in a random 0..2 nX5 array.
 * @author Gregory Morse
 */
public class A220176 extends LambdaSequence {

  /** Construct the sequence. */
  public A220176() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 5, Directions.VERTICAL_ANTIDIAGONAL, 3));
  }
}
