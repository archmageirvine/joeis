package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307884
 * @author Gregory Morse
 */
public class A307884 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307884() {
    super(0, k -> inverseRoot(2L * (k - 1L), (k + 1L) * (k + 1L)));
  }
}
