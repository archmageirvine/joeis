package irvine.oeis.a368;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A368370 AGM transform of triangular numbers.
 * @author Gregory Morse
 */
public class A368370 extends LambdaSequence {

  /** Construct the sequence. */
  public A368370() {
    super(1, n -> {
      final Q value = Rationals.SINGLETON.sum(1, n, k -> new Q(Z.valueOf(k).add(1).multiply(k), 2)).pow(n)
        .subtract(new Q(Z.valueOf(n).pow(n)).multiply(Rationals.SINGLETON.product(1, n,
        k -> new Q(Z.valueOf(k).add(1).multiply(k), 2))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
