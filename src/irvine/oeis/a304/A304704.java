package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A304704 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304704 extends KingNeighborTable {

  /** Construct the sequence. */
  public A304704() {
    super(Directions.KING, false, 1, 2, 4, 5, 6);
  }
}
