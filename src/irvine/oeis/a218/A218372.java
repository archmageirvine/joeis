package irvine.oeis.a218;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218372 T(n,k)=Hilltop maps: number of nXk binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, vertical or antidiagonal neighbor in a random 0..3 nXk array.
 * @author Gregory Morse
 */
public class A218372 extends HilltopMapTable {

  /** Construct the sequence. */
  public A218372() {
    super(3, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
