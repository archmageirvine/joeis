package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307819
 * @author Gregory Morse
 */
public class A307819 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307819() {
    super(0, k -> inverseRoot(2L * k, k * (k + 4L)));
  }
}
