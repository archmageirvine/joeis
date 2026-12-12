package irvine.oeis.a290;

import irvine.oeis.triangle.ColumnProductArray;

/**
 * A290217 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of g.f. Product_{i&gt;0} 1/(1 + Sum_{j=1..k} j*x^(j*i)).
 * @author Gregory Morse
 */
public class A290217 extends ColumnProductArray {

  /** Construct the sequence. */
  public A290217() {
    super(0, Weight.LINEAR, false, -1, false, false);
  }
}
