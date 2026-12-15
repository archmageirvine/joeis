package irvine.oeis.a337;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A337419
 * @author Gregory Morse
 */
public class A337419 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A337419() {
    super(0, k -> nested(2L * (k - 4L), -4L - k, false));
  }
}
