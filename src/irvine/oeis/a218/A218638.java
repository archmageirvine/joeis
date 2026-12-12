package irvine.oeis.a218;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218638 T(n,k)=Hilltop maps: number of nXk binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, diagonal or antidiagonal neighbor in a random 0..3 nXk array.
 * @author Gregory Morse
 */
public class A218638 extends HilltopMapTable {

  /** Construct the sequence. */
  public A218638() {
    super(3, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
