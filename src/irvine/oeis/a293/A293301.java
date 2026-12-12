package irvine.oeis.a293;

import irvine.oeis.triangle.ColumnProductArray;

/**
 * A293301 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. Product_{i&gt;0} 1/(Sum_{j=0..k} (-1)^j*x^(j*i)/j!).
 * @author Gregory Morse
 */
public class A293301 extends ColumnProductArray {

  /** Construct the sequence. */
  public A293301() {
    super(0, Weight.INVERSE_FACTORIAL, true, -1, false, true);
  }
}
