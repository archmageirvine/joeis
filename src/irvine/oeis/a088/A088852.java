package irvine.oeis.a088;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088852 Number of n X n matrices over GF(4) with characteristic polynomial x^(n-1) * (x-1).
 * @author Gregory Morse
 */
public class A088852 extends LambdaSequence {

  /** Construct the sequence. */
  public A088852() {
    super(1, n -> {
      final Q value = new Q(4, 3).multiply(new Q(Z.FOUR).pow(Z.valueOf(n).square().subtract(n).longValueExact())
        .subtract(new Q(Z.FOUR).pow(Z.valueOf(n).square().subtract(Z.TWO
        .multiply(n)).longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
