package irvine.oeis.a127;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A127057 Triangle T(n,k), partial row sums of the n-th row of A127013 read right to left.
 * @author Gregory Morse
 */
public class A127057 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A127057() {
    super(1, 1, 1, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(k, n, j -> Z.valueOf(n).mod(Z.valueOf(j)).equals(Z.valueOf(0)) ? new Q(n,
        j) : new Q(Z.valueOf(0)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
