package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307883 Square array read by descending antidiagonals: T(n, k) where column k is the expansion of 1/sqrt(1 - 2*(k+1)*x + ((k-1)*x)^2).
 * @author Gregory Morse
 */
public class A307883 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307883() {
    super(0, k -> inverseRoot(-2L * (k + 1L), (k - 1L) * (k - 1L)));
  }
}
