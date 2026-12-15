package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208000
 * @author Gregory Morse
 */
public class A208000 extends ArraySelector {

  /** Construct the sequence. */
  public A208000() {
    super(1, new GridColorPartitions(new int[][] {{1, -2}, {1, 2}, {2, -1}, {2, 1}}), 1, n -> new int[] {n, 4});
  }
}
