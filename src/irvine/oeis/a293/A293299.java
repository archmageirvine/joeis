package irvine.oeis.a293;

import irvine.oeis.triangle.ColumnProductArray;

/**
 * A293299 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. Product_{i&gt;0} 1/(Sum_{j=0..k} x^(j*i)/j!).
 * @author Gregory Morse
 */
public class A293299 extends ColumnProductArray {

  /** Construct the sequence. */
  public A293299() {
    super(0, Weight.INVERSE_FACTORIAL, false, -1, false, true);
  }
}
