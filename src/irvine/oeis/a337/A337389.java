package irvine.oeis.a337;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A337389
 * @author Gregory Morse
 */
public class A337389 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A337389() {
    super(0, k -> nested(-2L * (k + 4L), k - 4L, false));
  }
}
