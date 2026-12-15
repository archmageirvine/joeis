package irvine.oeis.a308;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A308035
 * @author Gregory Morse
 */
public class A308035 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A308035() {
    super(0, k -> motzkin(-1, 1 + 4L * k));
  }
}
