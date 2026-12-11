package irvine.oeis.a293;

import irvine.oeis.triangle.ColumnProductArray;

/**
 * A293202 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of g.f. Product_{i&gt;0} Sum_{j=0..k} j!*x^(j*i).
 * @author Gregory Morse
 */
public class A293202 extends ColumnProductArray {

  /** Construct the sequence. */
  public A293202() {
    super(0, Weight.FACTORIAL, false, 1, false, false);
  }
}
