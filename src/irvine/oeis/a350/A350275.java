package irvine.oeis.a350;

import irvine.oeis.triangle.EndofunctionComponentOrder;

/**
 * A350275 Irregular triangle read by rows: T(n,k) is the number of endofunctions on [n] whose fourth-largest component has size exactly k; n &gt;= 0, 0 &lt;= k &lt;= floor(n/4).
 * @author Gregory Morse
 */
public class A350275 extends EndofunctionComponentOrder {

  /** Construct the sequence. */
  public A350275() {
    super(4, true);
  }
}
