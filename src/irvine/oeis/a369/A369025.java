package irvine.oeis.a369;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A369025 Triangle read by rows: T(n, k) = floor(binomial(n, k - 1) * (k - 1)^(k - 1) * k *(n - k + 1)^(n - k) / 2).
 * @author Gregory Morse
 */
public class A369025 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A369025() {
    super(0, 0, 0, (n, k) -> {
      final Z root = Z.valueOf(k - 1).pow(Math.max(k - 1, 0));
      return Binomial.binomial(n, k - 1).multiply(root).multiply(k).multiply(Z.valueOf(n - k + 1).pow(n - k)).shiftRight(1);
    });
  }
}
