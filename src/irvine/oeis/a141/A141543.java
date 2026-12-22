package irvine.oeis.a141;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A141543 Triangle T(n,k) read by rows: T(n,2k)=k, T(n,2k+1) = k-n, for 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A141543 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A141543() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(k).isEven() ? new Q(k, 2) : new Q(Z.valueOf(k).subtract(1), 2).subtract(n);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
