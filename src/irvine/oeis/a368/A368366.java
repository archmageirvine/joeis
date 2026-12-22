package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A368366 AGM transform of positive integers (see Comments for definition).
 * @author Gregory Morse
 */
public class A368366 extends LambdaSequence {

  /** Construct the sequence. */
  public A368366() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n).pow(n)).multiply(new Q(Z.valueOf(n).add(1), 2).pow(n)
        .subtract(Functions.FACTORIAL.z(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
