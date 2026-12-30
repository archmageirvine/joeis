package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A241500 Triangle T(n,k): number of ways of partitioning the n-element multiset {1,1,2,3,...,n-1} into exactly k nonempty parts, n&gt;=1 and 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A241500 extends LambdaTriangle {

  /** Construct the sequence. */
  public A241500() {
    super(1, 1, 1, (n, k) -> Functions.STIRLING2.z(n - 1, k).add(Functions.STIRLING2.z(n - 1, k - 1))
      .add(n == 1 ? Z.ZERO : Binomial.binomial(k, 2).multiply(Functions.STIRLING2.z(n - 2, k))));
  }
}
