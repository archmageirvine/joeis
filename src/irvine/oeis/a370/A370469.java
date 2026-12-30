package irvine.oeis.a370;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A370469 Triangle read by columns where T(n,k) is the number of points in Z^n such that |x1| + ... + |xn| = k, |x1|, ..., |xn| &gt; 0.
 * @author Gregory Morse
 */
public class A370469 extends LambdaTriangle {

  /** Construct the sequence. */
  public A370469() {
    super(1, 1, 1, (n, k) -> Binomial.binomial(n - 1, k - 1).shiftLeft(k));
  }
}
