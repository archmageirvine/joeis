package irvine.oeis.a121;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A121334 Triangle, read by rows, where T(n,k) = C( n*(n+1)/2 + n-k, n-k), for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A121334 extends LambdaTriangle {

  /** Construct the sequence. */
  public A121334() {
    super(0, (n, k) -> Binomial.binomial(n * (n + 1L) / 2 + n - k, n - k));
  }
}
