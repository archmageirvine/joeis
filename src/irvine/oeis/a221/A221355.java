package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageRank;

/**
 * A221355 Sum of neighbor maps: log base 2 of the number of n X n binary arrays indicating the locations of corresponding elements equal to the sum mod 2 of their horizontal, diagonal and antidiagonal neighbors in a random 0..1 n X n array.
 * @author Gregory Morse
 */
public class A221355 extends LambdaSequence {

  /** Construct the sequence. */
  public A221355() {
    super(1, n -> NeighborSumImageRank.rank(Math.toIntExact(n), Math.toIntExact(n), Directions.DIAGONAL_ANTIDIAGONAL));
  }
}
