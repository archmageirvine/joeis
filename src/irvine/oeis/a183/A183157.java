package irvine.oeis.a183;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A183157 Triangle read by rows: T(n,k) is the number of partial isometries of an n-chain of height k (height of alpha = |Im(alpha)|).
 * @author Gregory Morse
 */
public class A183157 extends LambdaTriangle {

  /** Construct the sequence. */
  public A183157() {
    super(0, (n, k) -> {
      if (k == 0) {
        return Z.ONE;
      }
      return k == 1 ? Z.valueOf(n).square() : Binomial.binomial(n, k).multiply2().multiply(2L * n - k + 1).divide(k + 1);
    });
  }
}
