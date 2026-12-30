package irvine.oeis.a108;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A108131 Array read by antidiagonals: A(k,n) = C(n^k, n).
 * @author Gregory Morse
 */
public class A108131 extends LambdaArray {

  /** Construct the sequence. */
  public A108131() {
    super(0, (n, k) -> Binomial.binomial(Z.valueOf(n).pow(k + 1), Z.valueOf(n)));
  }
}
