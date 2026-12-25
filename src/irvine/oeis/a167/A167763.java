package irvine.oeis.a167;

import irvine.oeis.triangle.PendularTriangle;

/**
 * A167763 Pendular triangle (p=0), read by rows, where row n is formed from row n-1 by the recurrence: if n &gt; 2k, T(n,k) = T(n,n-k) + T(n-1,k), otherwise T(n,k) = T(n,n-1-k) + p*T(n-1,k), for n &gt;= k &lt;= 0, with T(n,0) = 1 and T(n,n) = 0^n.
 * @author Gregory Morse
 */
public class A167763 extends PendularTriangle {

  /** Construct the sequence. */
  public A167763() {
    super(0);
  }
}
