package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208782 Number of n X 2 nonnegative integer arrays with new values 0 upwards introduced in row major order and no element equal to any antidiagonal neighbor (colorings ignoring permutations of colors).
 * @author Gregory Morse
 */
public class A208782 extends ArraySelector {

  /** Construct the sequence. */
  public A208782() {
    super(1, new GridColorPartitions(new int[][] {{1, -1}}), 1, n -> new int[] {n, 2});
  }
}
