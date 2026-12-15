package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208784
 * @author Gregory Morse
 */
public class A208784 extends ArraySelector {

  /** Construct the sequence. */
  public A208784() {
    super(1, new GridColorPartitions(new int[][] {{1, -1}}), 1, n -> new int[] {n, 4});
  }
}
