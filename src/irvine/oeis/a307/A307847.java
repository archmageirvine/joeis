package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307847
 * @author Gregory Morse
 */
public class A307847 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307847() {
    super(0, k -> inverseRoot(-2, 1 - 4L * k * k));
  }
}
