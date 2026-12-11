package irvine.oeis.a218;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;

/**
 * A218280 Hilltop maps: number of n X n binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or vertical neighbor in a random 0..4 n X n array.
 * @author Gregory Morse
 */
public class A218280 extends LambdaSequence {

  /** Construct the sequence. */
  public A218280() {
    super(1, n -> HilltopMapTable.count(Math.toIntExact(n), Math.toIntExact(n), 4, Directions.VERTICAL));
  }
}
