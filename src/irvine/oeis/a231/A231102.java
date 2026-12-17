package irvine.oeis.a231;

import irvine.oeis.array.SlantedNeighborArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231102 Number of n X n 0..3 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A231102 extends ArraySelector {

  /** Construct the sequence. */
  public A231102() {
    super(1, new SlantedNeighborArrays(4, true, true), 1, 1, n -> new int[] {n, n}, true);
  }
}
