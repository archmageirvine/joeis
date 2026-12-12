package irvine.oeis.a293;

import irvine.oeis.triangle.ColumnProductArray;

/**
 * A293388 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of g.f. Product_{i&gt;0} (1 + Sum_{j=1..k} (-1)^j*j*x^(j*i))^2.
 * @author Gregory Morse
 */
public class A293388 extends ColumnProductArray {

  /** Construct the sequence. */
  public A293388() {
    super(0, Weight.LINEAR, true, 2, false, false);
  }
}
