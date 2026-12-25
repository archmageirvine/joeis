package irvine.oeis.a350;

import irvine.oeis.triangle.EndofunctionComponentOrder;

/**
 * A350079 Triangle read by rows: T(n,k) is the number of endofunctions on [n] whose second-smallest component has size exactly k; n &gt;= 0, 0 &lt;= k &lt;= max(0,n-1).
 * @author Gregory Morse
 */
public class A350079 extends EndofunctionComponentOrder {

  /** Construct the sequence. */
  public A350079() {
    super(2, false);
  }
}
