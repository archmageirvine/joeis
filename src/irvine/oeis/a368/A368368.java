package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A368368 AGM transform of squares.
 * @author Gregory Morse
 */
public class A368368 extends LambdaSequence {

  /** Construct the sequence. */
  public A368368() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n).add(1).multiply(n).multiply(Z.valueOf(2).multiply(n).add(1)), 6).pow(n)
        .subtract(Z.valueOf(n).pow(n).multiply(Functions.FACTORIAL.z(n).pow(2)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
