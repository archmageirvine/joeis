package irvine.oeis.a337;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A337464
 * @author Gregory Morse
 */
public class A337464 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A337464() {
    super(0, k -> nested(2L * (k - 4L), -4L - k, true));
  }
}
