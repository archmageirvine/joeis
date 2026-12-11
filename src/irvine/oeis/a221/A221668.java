package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A221668 Sum of neighbor maps: number of 3Xn binary arrays indicating the locations of corresponding elements equal to the sum mod 3 of their horizontal, diagonal and antidiagonal neighbors in a random 0..2 3Xn array.
 * @author Gregory Morse
 */
public class A221668 extends LambdaSequence {

  /** Construct the sequence. */
  public A221668() {
    super(1, n -> NeighborSumImageCount.count(3, Math.toIntExact(n), Directions.DIAGONAL_ANTIDIAGONAL, 3));
  }
}
