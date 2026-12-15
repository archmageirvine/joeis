package irvine.oeis.a306;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A306684
 * @author Gregory Morse
 */
public class A306684 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A306684() {
    super(0, k -> motzkin(-1, 1 - 4L * k));
  }
}
