package irvine.oeis.a293;

import irvine.oeis.triangle.ColumnProductArray;

/**
 * A293386 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of g.f. Product_{i&gt;0} 1/(1 + Sum_{j=1..k} j*x^(j*i))^2.
 * @author Gregory Morse
 */
public class A293386 extends ColumnProductArray {

  /** Construct the sequence. */
  public A293386() {
    super(0, Weight.LINEAR, false, -2, false, false);
  }
}
