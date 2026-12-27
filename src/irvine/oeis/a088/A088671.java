package irvine.oeis.a088;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088671 Number of n X n matrices over GF(3) with characteristic polynomial x^(n-1) * (x-1).
 * @author Gregory Morse
 */
public class A088671 extends LambdaSequence {

  /** Construct the sequence. */
  public A088671() {
    super(1, n -> {
      final Q value = new Q(3, 2).multiply(new Q(Z.THREE).pow(Z.valueOf(n).square().subtract(n).longValueExact())
        .subtract(new Q(Z.THREE).pow(Z.valueOf(n).square().subtract(Z.TWO
        .multiply(n)).longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
