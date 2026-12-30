package irvine.oeis.a203;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A203092 Triangular array read by rows. T(n,k) is the number of partial functions on {1,2,...,n} that are endofunctions with no cycles of length &gt; 1 that have exactly k components.
 * @author Gregory Morse
 */
public class A203092 extends LambdaTriangle {

  /** Construct the sequence. */
  public A203092() {
    super(0, (n, k) -> k == 0 ? Z.ONE : Integers.SINGLETON.sum(k, n, j ->
      Binomial.binomial(n, j).multiply(Binomial.binomial(j, k))
        .multiply(j.longValue() == k ? Z.ONE : Z.valueOf(j).pow(j - k - 1).multiply(k))));
  }
}
