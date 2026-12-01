package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A303896 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303896 extends KingNeighborTable {

  /** Construct the sequence. */
  public A303896() {
    super(Directions.KING, false, 1, 2, 3, 4);
  }
}
