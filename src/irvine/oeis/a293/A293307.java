package irvine.oeis.a293;

import irvine.oeis.triangle.ColumnProductArray;

/**
 * A293307 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of g.f. Product_{i&gt;0} 1/(1 + Sum_{j=1..k} (-1)^j*j*x^(j*i)).
 * @author Gregory Morse
 */
public class A293307 extends ColumnProductArray {

  /** Construct the sequence. */
  public A293307() {
    super(0, Weight.LINEAR, true, -1, false, false);
  }
}
