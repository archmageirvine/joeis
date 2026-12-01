package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298629 T(n,k)=Number of nXk 0..1 arrays with every element equal to 2, 3, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298629 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298629() {
    super(Directions.KING, true, 2, 3, 4, 5, 7);
  }
}
