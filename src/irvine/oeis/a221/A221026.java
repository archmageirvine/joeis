package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageRank;

/**
 * A221026 Sum of neighbor maps: log base 2 of the number of nX6 binary arrays indicating the locations of corresponding elements equal to the sum mod 2 of their horizontal, vertical and antidiagonal neighbors in a random 0..1 nX6 array.
 * @author Gregory Morse
 */
public class A221026 extends LambdaSequence {

  /** Construct the sequence. */
  public A221026() {
    super(1, n -> NeighborSumImageRank.rank(Math.toIntExact(n), 6, Directions.VERTICAL_ANTIDIAGONAL));
  }
}
