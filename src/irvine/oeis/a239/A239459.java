package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239459 Concatenation of n^3 and n.
 * @author Gregory Morse
 */
public class A239459 extends LambdaSequence {

  /** Construct the sequence. */
  public A239459() {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(n).pow(3)).multiply(new Q(Z.valueOf(10)).pow(Math.max(1,
        Functions.DIGIT_LENGTH.i(10, Z.valueOf(n))))).add(n);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
