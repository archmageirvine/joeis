package irvine.oeis.a292;

import irvine.oeis.triangle.ColumnProductArray;

/**
 * A292577 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of g.f. Product_{i&gt;0} 1/(1 + Sum_{j=1..k} (-1)^j*j*x^(j*i))^2.
 * @author Gregory Morse
 */
public class A292577 extends ColumnProductArray {

  /** Construct the sequence. */
  public A292577() {
    super(0, Weight.LINEAR, true, -2, false, false);
  }
}
