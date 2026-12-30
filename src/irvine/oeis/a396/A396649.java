package irvine.oeis.a396;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A396649 Array read by ascending antidiagonals: A(n, k) = (-1)^k*(n - 3*k)*binomial(n+k-1, k) / n for n &gt; 0, T(0, 0) = 1, and T(0, k) = (-1)^(k+1)*3 for k &gt; 0.
 * @author Gregory Morse
 */
public class A396649 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A396649() {
    super(0, 0, 0, 1, (n, k) -> {
      if (k == 0) {
        return Z.ONE;
      }
      final Z t = Functions.BINOMIAL.z(n + k - 1, k).subtract(Functions.BINOMIAL.z(n + k - 1, k - 1).multiply(3));
      return (k & 1) == 0 ? t : t.negate();
    });
  }
}
