package irvine.oeis.a121;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A121335 Triangle, read by rows, where T(n,k) = C( n*(n+1)/2 + n-k + 1, n-k), for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A121335 extends LambdaTriangle {

  /** Construct the sequence. */
  public A121335() {
    super(0, (n, k) -> Binomial.binomial(n * (n + 1L) / 2 + n - k + 1, n - k));
  }
}
