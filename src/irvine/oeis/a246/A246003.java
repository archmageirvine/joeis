package irvine.oeis.a246;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A246003 Floor(m^n/n) with n &gt;= m &gt;= 1.
 * @author Gregory Morse
 */
public class A246003 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A246003() {
    super(1, 1, 1, (n, m) -> new Q(Z.valueOf(m).pow(n), n).floor());
  }
}
