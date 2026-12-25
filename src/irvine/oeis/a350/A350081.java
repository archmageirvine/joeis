package irvine.oeis.a350;

import irvine.oeis.triangle.EndofunctionComponentOrder;

/**
 * A350081 Triangle read by rows: T(n,k) is the number of endofunctions on [n] whose third-smallest component has size exactly k; n &gt;= 0, 0 &lt;= k &lt;= max(0,n-2).
 * @author Gregory Morse
 */
public class A350081 extends EndofunctionComponentOrder {

  /** Construct the sequence. */
  public A350081() {
    super(3, false);
  }
}
