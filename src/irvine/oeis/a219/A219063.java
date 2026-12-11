package irvine.oeis.a219;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A219063 T(n,k)=Hilltop maps: number of nXk binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, diagonal or antidiagonal neighbor in a random 0..2 nXk array.
 * @author Gregory Morse
 */
public class A219063 extends HilltopMapTable {

  /** Construct the sequence. */
  public A219063() {
    super(2, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
