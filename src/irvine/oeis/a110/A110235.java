package irvine.oeis.a110;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A110235 Triangle read by rows: T(n,k)(1&lt;=k&lt;=n) is the number of peakless Motzkin paths of length n having k (1,0) steps (can be easily translated into RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A110235 extends LambdaTriangle {

  /** Construct the sequence. */
  public A110235() {
    super(1, 1, 1, (n, k) -> {
      final int m = (n + k) / 2;
      return ((n + k) & 1) == 0 ? Binomial.binomial(m, k).multiply(Binomial.binomial(m, k - 1)).divide(m) : Z.ZERO;
    });
  }
}
