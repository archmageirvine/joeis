package irvine.oeis.a230;

import irvine.oeis.array.SlantedNeighborArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230178 Number of n X n 0..2 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230178 extends ArraySelector {

  /** Construct the sequence. */
  public A230178() {
    super(1, new SlantedNeighborArrays(3, false, false), 1, 1, n -> new int[] {n, n}, true);
  }
}
