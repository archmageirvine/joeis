package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307910
 * @author Gregory Morse
 */
public class A307910 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307910() {
    super(0, k -> inverseRoot(-2L * k, k * (k - 4L)));
  }
}
