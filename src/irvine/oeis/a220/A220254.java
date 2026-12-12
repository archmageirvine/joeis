package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborSumImageCount;
import irvine.oeis.triangle.LambdaArray;

/**
 * A220254 T(n,k)=Sum of neighbor maps: number of nXk binary arrays indicating the locations of corresponding elements equal to the sum mod 3 of their king-move neighbors in a random 0..2 nXk array.
 * @author Gregory Morse
 */
public class A220254 extends LambdaArray {

  /** Construct the sequence. */
  public A220254() {
    super(1, 1, 1, -1, (n, k) -> NeighborSumImageCount.count(n, k, Directions.KING, 3));
  }
}
