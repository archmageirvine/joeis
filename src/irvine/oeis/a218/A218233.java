package irvine.oeis.a218;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218233 T(n,k)=Hilltop maps: number of nXk binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, vertical or antidiagonal neighbor in a random 0..2 nXk array.
 * @author Gregory Morse
 */
public class A218233 extends HilltopMapTable {

  /** Construct the sequence. */
  public A218233() {
    super(2, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
