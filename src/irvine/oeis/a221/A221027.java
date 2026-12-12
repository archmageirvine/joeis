package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageRank;

/**
 * A221027 Sum of neighbor maps: log base 2 of the number of nX7 binary arrays indicating the locations of corresponding elements equal to the sum mod 2 of their horizontal, vertical and antidiagonal neighbors in a random 0..1 nX7 array.
 * @author Gregory Morse
 */
public class A221027 extends LambdaSequence {

  /** Construct the sequence. */
  public A221027() {
    super(1, n -> NeighborSumImageRank.rank(Math.toIntExact(n), 7, Directions.VERTICAL_ANTIDIAGONAL));
  }
}
