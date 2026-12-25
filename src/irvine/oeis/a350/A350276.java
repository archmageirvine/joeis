package irvine.oeis.a350;

import irvine.oeis.triangle.EndofunctionComponentOrder;

/**
 * A350276 Irregular triangle read by rows: T(n,k) is the number of endofunctions on [n] whose fourth-smallest component has size exactly k; n &gt;= 0, 0 &lt;= k &lt;= max(0,n-3).
 * @author Gregory Morse
 */
public class A350276 extends EndofunctionComponentOrder {

  /** Construct the sequence. */
  public A350276() {
    super(4, false);
  }
}
