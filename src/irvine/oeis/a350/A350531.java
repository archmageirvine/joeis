package irvine.oeis.a350;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000670;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A350531 Triangle read by rows: T(n,k) is the number of labeled loop-threshold graphs on vertex set [n] with k components, for n &gt;= 1 and 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A350531 extends LambdaTriangle {

  private static final A000670 ORDERED = new A000670();

  /** Construct the sequence. */
  public A350531() {
    super(1, 1, 1, (n, k) -> k.equals(n) ? Z.valueOf(n + 1) : Binomial.binomial(n, k - 1).multiply(ORDERED.a(n - k + 1)));
  }
}
