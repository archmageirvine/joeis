package irvine.oeis.a264;

import irvine.oeis.triangle.Inverse;

/**
 * A264434 Triangle read by rows, inverse Bell transform of the third-order Bell numbers, T(n,k) for n &gt;= 0 and 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A264434 extends Inverse {

  /** Construct the sequence. */
  public A264434() {
    super(0, new A264433());
  }
}
