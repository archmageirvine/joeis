package irvine.oeis.a350;

import irvine.oeis.triangle.EndofunctionCycleTriangle;

/**
 * A350454 Number T(n,k) of endofunctions on [n] with exactly k fixed points, none of which are isolated; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n/2, read by rows.
 * @author Gregory Morse
 */
public class A350454 extends EndofunctionCycleTriangle {

  /** Construct the sequence. */
  public A350454() {
    super(true);
  }
}
