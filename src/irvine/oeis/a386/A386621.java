package irvine.oeis.a386;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A386621
 * @author Gregory Morse
 */
public class A386621 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A386621() {
    super(0, k -> inverseRoot(-4L * k, -4));
  }
}
