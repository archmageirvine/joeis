package irvine.oeis.a140;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A140586 Triangle t(n,m) read by rows: t(n,m) = binomial(n,m) if m &lt;= floor(n/3) or m &gt;= floor(2n/3), otherwise t(n,m)=0.
 * @author Gregory Morse
 */
public class A140586 extends LambdaTriangle {

  /** Construct the sequence. */
  public A140586() {
    super(1, 0, 0, (n, k) -> k > n / 3 && k < 2L * n / 3 ? Z.ZERO : Binomial.binomial(n, k));
  }
}
