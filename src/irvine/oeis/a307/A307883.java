package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307883
 * @author Gregory Morse
 */
public class A307883 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307883() {
    super(0, k -> inverseRoot(-2L * (k + 1L), (k - 1L) * (k - 1L)));
  }
}
