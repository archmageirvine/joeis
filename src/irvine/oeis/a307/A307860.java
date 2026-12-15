package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307860
 * @author Gregory Morse
 */
public class A307860 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307860() {
    super(0, k -> inverseRoot(-2, 1 + 4L * k));
  }
}
