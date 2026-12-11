package irvine.oeis.a218;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218288 T(n,k)=Hilltop maps: number of nXk binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or vertical neighbor in a random 0..4 nXk array.
 * @author Gregory Morse
 */
public class A218288 extends HilltopMapTable {

  /** Construct the sequence. */
  public A218288() {
    super(4, Directions.VERTICAL);
  }
}
