package irvine.oeis.a230;

import irvine.oeis.array.SlantedNeighborArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230609 Number of n X n 0..2 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230609 extends ArraySelector {

  /** Construct the sequence. */
  public A230609() {
    super(1, new SlantedNeighborArrays(3, true, false), 1, 1, n -> new int[] {n, n}, true);
  }
}
