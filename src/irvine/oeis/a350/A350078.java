package irvine.oeis.a350;

import irvine.oeis.triangle.EndofunctionComponentOrder;

/**
 * A350078 Irregular triangle read by rows: T(n,k) is the number of endofunctions on [n] whose second-largest component has size exactly k; n &gt;= 0, 0 &lt;= k &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A350078 extends EndofunctionComponentOrder {

  /** Construct the sequence. */
  public A350078() {
    super(2, true);
  }
}
