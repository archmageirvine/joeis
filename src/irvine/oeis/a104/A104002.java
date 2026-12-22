package irvine.oeis.a104;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A104002 Triangle T(n,k) read by rows: number of permutations in S_n avoiding all k-length patterns that start with 1 except one fixed pattern and containing it exactly once.
 * @author Gregory Morse
 */
public class A104002 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A104002() {
    super(2, 2, 2, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).subtract(k).add(1)).multiply(new Q(Z.valueOf(k).subtract(1)).pow(Z.valueOf(n)
        .subtract(k).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
