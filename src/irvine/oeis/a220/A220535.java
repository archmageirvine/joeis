package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220535 Equals one maps: number of nX4 binary arrays indicating the locations of corresponding elements equal to exactly one of their horizontal, diagonal and antidiagonal neighbors in a random 0..1 nX4 array.
 * @author Gregory Morse
 */
public class A220535 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220535() {
    super(4, 2, Directions.DIAGONAL_ANTIDIAGONAL, 1);
  }
}
