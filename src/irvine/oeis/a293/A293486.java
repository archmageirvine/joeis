package irvine.oeis.a293;

import irvine.oeis.triangle.ColumnProductArray;

/**
 * A293486 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. Product_{i&gt;0} Sum_{j=0..k} x^(j*(2*i-1))/j!.
 * @author Gregory Morse
 */
public class A293486 extends ColumnProductArray {

  /** Construct the sequence. */
  public A293486() {
    super(0, Weight.INVERSE_FACTORIAL, false, 1, true, true);
  }
}
