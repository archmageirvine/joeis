package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307968
 * @author Gregory Morse
 */
public class A307968 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307968() {
    super(0, k -> motzkin(k, k * (k + 4L)));
  }
}
