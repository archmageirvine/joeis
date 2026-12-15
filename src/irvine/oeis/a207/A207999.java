package irvine.oeis.a207;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207999
 * @author Gregory Morse
 */
public class A207999 extends ArraySelector {

  /** Construct the sequence. */
  public A207999() {
    super(1, new GridColorPartitions(new int[][] {{1, -2}, {1, 2}, {2, -1}, {2, 1}}), 1, n -> new int[] {n, 3});
  }
}
