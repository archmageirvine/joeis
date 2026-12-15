package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208781
 * @author Gregory Morse
 */
public class A208781 extends ArraySelector {

  /** Construct the sequence. */
  public A208781() {
    super(1, new GridColorPartitions(new int[][] {{1, -1}}), 1, n -> new int[] {n, n});
  }
}
