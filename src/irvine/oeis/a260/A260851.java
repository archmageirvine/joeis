package irvine.oeis.a260;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A260851 a(n) in base n is the concatenation of the base n expansions of (1, 2, 3, ..., n-1, n, n-1, ..., 3, 2, 1).
 * @author Gregory Morse
 */
public class A260851 extends LambdaSequence {

  /** Construct the sequence. */
  public A260851() {
    super(1, n -> {
      final Q value = Rationals.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(), i -> new Q(Z.valueOf(i))
        .multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(2).multiply(n).subtract(i).longValueExact())
        .add(Z.valueOf(n).pow(Z.valueOf(i).subtract(1))))).add(Z.valueOf(n).pow(n));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
