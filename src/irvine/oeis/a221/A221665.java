package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A221665 Sum of neighbor maps: number of nX4 binary arrays indicating the locations of corresponding elements equal to the sum mod 3 of their horizontal, diagonal and antidiagonal neighbors in a random 0..2 nX4 array.
 * @author Gregory Morse
 */
public class A221665 extends LambdaSequence {

  /** Construct the sequence. */
  public A221665() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 4, Directions.DIAGONAL_ANTIDIAGONAL, 3));
  }
}
