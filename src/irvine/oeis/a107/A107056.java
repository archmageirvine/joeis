package irvine.oeis.a107;

import irvine.math.z.Binomial;
import irvine.oeis.a010.A010842;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A107056 Matrix inverse of A103247, so that T(n,k) = C(n,k)*A010842(n-k), read by rows.
 * @author Gregory Morse
 */
public class A107056 extends LambdaTriangle {

  /** Construct the sequence. */
  public A107056() {
    this(new A010842());
  }

  private A107056(final A010842 c) {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(c.a(n - k)));
  }
}
