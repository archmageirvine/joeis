package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208781 Number of n X n nonnegative integer arrays with new values 0 upwards introduced in row major order and no element equal to any antidiagonal neighbor (colorings ignoring permutations of colors).
 * @author Gregory Morse
 */
public class A208781 extends ArraySelector {

  /** Construct the sequence. */
  public A208781() {
    super(1, new GridColorPartitions(new int[][] {{1, -1}}), 1, n -> new int[] {n, n});
  }
}
