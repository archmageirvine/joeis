package irvine.oeis.a234;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A234252 a(n) = ((n-1)^(n+1) + (-1)^n*(n+1)^(n-1))/(n^2).
 * @author Gregory Morse
 */
public class A234252 extends LambdaSequence {

  /** Construct the sequence. */
  public A234252() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n).subtract(1).pow(Z.valueOf(n).add(1)).add(Z.valueOf(-1).pow(n)
        .multiply(Z.valueOf(n).add(1).pow(Z.valueOf(n).subtract(1)))), Z.valueOf(n).pow(2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
