package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208783
 * @author Gregory Morse
 */
public class A208783 extends ArraySelector {

  /** Construct the sequence. */
  public A208783() {
    super(1, new GridColorPartitions(new int[][] {{1, -1}}), 1, n -> new int[] {n, 3});
  }
}
