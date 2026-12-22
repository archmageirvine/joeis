package irvine.oeis.a088;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088853 Number of n X n matrices over GF(5) with characteristic polynomial x^(n-1) * (x-1).
 * @author Gregory Morse
 */
public class A088853 extends LambdaSequence {

  /** Construct the sequence. */
  public A088853() {
    super(1, n -> {
      final Q value = new Q(5, 4).multiply(new Q(Z.valueOf(5)).pow(Z.valueOf(n).pow(2).subtract(n).longValueExact())
        .subtract(new Q(Z.valueOf(5)).pow(Z.valueOf(n).pow(2).subtract(Z.valueOf(2)
        .multiply(n)).longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
