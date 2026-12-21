package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A105197 Triangle, read by rows, of Stirling numbers of second kind, S2(n,k), multiplied by k^k, for n &gt;= 1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A105197 extends LambdaTriangle {

  /** Construct the sequence. */
  public A105197() {
    super(1, 1, 1, (n, k) -> Functions.STIRLING2.z(n, k).multiply(Z.valueOf(k).pow(k)));
  }
}
