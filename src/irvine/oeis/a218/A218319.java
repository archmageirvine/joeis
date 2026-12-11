package irvine.oeis.a218;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218319 T(n,k)=Hilltop maps: number of nXk binary arrays indicating the locations of corresponding elements not exceeded by any king-move neighbor in a random 0..2 nXk array.
 * @author Gregory Morse
 */
public class A218319 extends HilltopMapTable {

  /** Construct the sequence. */
  public A218319() {
    super(2, Directions.KING);
  }
}
