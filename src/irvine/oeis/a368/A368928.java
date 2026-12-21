package irvine.oeis.a368;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A368928 Triangle read by rows where T(n,k) is the number of labeled loop-graphs with n vertices and n edges, k of which are loops.
 * @author Gregory Morse
 */
public class A368928 extends LambdaTriangle {

  /** Construct the sequence. */
  public A368928() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Binomial.binomial(n * (n - 1L) / 2, n - k)));
  }
}
