package irvine.oeis.a133;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A133495 a(n) = (((n^n)^n)/(n^n)/n)-((n^n)/n)-n.
 * @author Gregory Morse
 */
public class A133495 extends LambdaSequence {

  /** Construct the sequence. */
  public A133495() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n).pow(n).pow(n), Z.valueOf(n).pow(n)).divide(n).subtract(new Q(Z.valueOf(n).pow(n),
        n)).subtract(n);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
