package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208000 Number of nX4 nonnegative integer arrays with new values 0 upwards introduced in row major order and no element equal to any knight-move neighbor (colorings ignoring permutations of colors).
 * @author Gregory Morse
 */
public class A208000 extends ArraySelector {

  /** Construct the sequence. */
  public A208000() {
    super(1, new GridColorPartitions(new int[][] {{1, -2}, {1, 2}, {2, -1}, {2, 1}}), 1, n -> new int[] {n, 4});
  }
}
