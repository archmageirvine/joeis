package irvine.oeis.a355;

import irvine.oeis.GaussianBinomialTransforms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A355401 Triangle read by rows: T(n, k) = Sum_{i=1..n-k} inverse-q-binomial(n-k-1, i-1) * q-binomial(n-2+i, n-2) for 0 &lt; k &lt; n with initial values T(n, 0) = 0 for n &gt; 0 and T(n, n) = 1 for n &gt;= 0, here q = 2.
 * for 0 &lt; k &lt; n with initial values T(n, 0) = 0 for n &gt; 0 and T(n, n) = 1 for n &gt;= 0, here q = 2.
 * @author Gregory Morse
 */
public class A355401 extends LambdaTriangle {

  /** Construct the sequence. */
  public A355401() {
    super(0, GaussianBinomialTransforms::inverseProduct);
  }
}
