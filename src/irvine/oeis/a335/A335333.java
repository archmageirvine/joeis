package irvine.oeis.a335;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A335333
 * @author Gregory Morse
 */
public class A335333 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A335333() {
    super(0, k -> inverseRoot(-4L * k - 2, 1));
  }
}
