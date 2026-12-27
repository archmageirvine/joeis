package irvine.oeis.a264;

import irvine.oeis.a111.A111594;

/**
 * A264433 Triangle read by rows, Bell transform of the third-order Bell numbers, T(n,k) for n &gt;= 0 and 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A264433 extends A111594 {

  /** Construct the sequence. */
  public A264433() {
    super(0, new A264432());
  }
}
