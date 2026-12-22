package irvine.oeis.a173;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A173261 Array T(n,k) read by antidiagonals: T(n,2k)=1, T(n,2k+1)=n, n&gt;=2, k&gt;=0.
 * @author Gregory Morse
 */
public class A173261 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A173261() {
    super(2, 0, 2, 1, (n, k) -> {
      final Q value = new Q(1, 2).multiply(Z.valueOf(n).add(3).subtract(Z.valueOf(n).add(1).multiply(Z.NEG_ONE.pow(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
