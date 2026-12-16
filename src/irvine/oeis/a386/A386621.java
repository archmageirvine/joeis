package irvine.oeis.a386;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A386621 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of 1/sqrt(1 - 4*k*x - 4*x^2).
 * @author Gregory Morse
 */
public class A386621 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A386621() {
    super(0, k -> inverseRoot(-4L * k, -4));
  }
}
