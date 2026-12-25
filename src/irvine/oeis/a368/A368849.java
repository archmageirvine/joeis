package irvine.oeis.a368;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A368849 Triangle read by rows: T(n, k) = binomial(n, k - 1)*(k - 1)^(k - 1)*(n - k)*(n - k + 1)^(n - k).
 * @author Gregory Morse
 */
public class A368849 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A368849() {
    super(0, 0, 0, (n, k) -> {
      final Z root = Z.valueOf(k - 1).pow(Math.max(k - 1, 0));
      return Binomial.binomial(n, k - 1).multiply(root).multiply(n - k).multiply(Z.valueOf(n - k + 1).pow(n - k));
    });
  }
}
