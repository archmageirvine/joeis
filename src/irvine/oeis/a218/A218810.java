package irvine.oeis.a218;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218810 T(n,k)=Hilltop maps: number of nXk binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or antidiagonal neighbor in a random 0..3 nXk array.
 * @author Gregory Morse
 */
public class A218810 extends HilltopMapTable {

  /** Construct the sequence. */
  public A218810() {
    super(3, Directions.HORIZONTAL_ANTIDIAGONAL);
  }
}
