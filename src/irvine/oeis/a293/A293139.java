package irvine.oeis.a293;

import irvine.oeis.triangle.ColumnProductArray;

/**
 * A293139 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. Product_{i&gt;0} Sum_{j=0..k} (-1)^j*x^(j*i)/j!.
 * @author Gregory Morse
 */
public class A293139 extends ColumnProductArray {

  /** Construct the sequence. */
  public A293139() {
    super(0, Weight.INVERSE_FACTORIAL, true, 1, false, true);
  }
}
