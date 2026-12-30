package irvine.oeis.a163;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A163945 Triangle interpolating between (-1)^n (A033999) and the swinging factorial function (A056040) restricted to odd indices (2n+1)$ (A002457), read by rows.
 * @author Gregory Morse
 */
public class A163945 extends LambdaTriangle {

  /** Construct the sequence. */
  public A163945() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Binomial.binomial(2L * k, k))
      .multiply(((n - k) & 1) == 0 ? 2L * k + 1 : -2L * k - 1));
  }
}
