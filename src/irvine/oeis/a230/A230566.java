package irvine.oeis.a230;

import irvine.oeis.array.SlantedNeighborArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230566 Number of n X n 0..4 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 5, and upper left element zero.
 * @author Gregory Morse
 */
public class A230566 extends ArraySelector {

  /** Construct the sequence. */
  public A230566() {
    super(1, new SlantedNeighborArrays(5, true, false), 1, 1, n -> new int[] {n, n}, true);
  }
}
