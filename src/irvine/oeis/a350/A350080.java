package irvine.oeis.a350;

import irvine.oeis.triangle.EndofunctionComponentOrder;

/**
 * A350080 Irregular triangle read by rows: T(n,k) is the number of endofunctions on [n] whose third-largest component has size exactly k; n &gt;= 0, 0 &lt;= k &lt;= floor(n/3).
 * @author Gregory Morse
 */
public class A350080 extends EndofunctionComponentOrder {

  /** Construct the sequence. */
  public A350080() {
    super(3, true);
  }
}
