package irvine.oeis.a218;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218196 T(n,k)=Hilltop maps: number of nXk binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or vertical neighbor in a random 0..3 nXk array.
 * @author Gregory Morse
 */
public class A218196 extends HilltopMapTable {

  /** Construct the sequence. */
  public A218196() {
    super(3, Directions.VERTICAL);
  }
}
