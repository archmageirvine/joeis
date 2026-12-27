package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A155169 Triangle sequence:t(n,m)=(2 n - Binomial[n, m] + m! + (-m + n)!).
 * @author Gregory Morse
 */
public class A155169 extends LambdaTriangle {

  /** Construct the sequence. */
  public A155169() {
    super(0, (n, k) -> Functions.FACTORIAL.z(k).add(Functions.FACTORIAL.z(n - k))
      .add(2L * n).subtract(Functions.BINOMIAL.z(n, k)));
  }
}
