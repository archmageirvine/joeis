package irvine.oeis.a129;

import irvine.oeis.triangle.SkewDyckFactorTriangle;

/**
 * A129154 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having k primitive Dyck factors (n &gt;= 0; 0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A129154 extends SkewDyckFactorTriangle {

  /** Construct the sequence. */
  public A129154() {
    super(0, n -> n, Factor.DYCK);
  }
}
