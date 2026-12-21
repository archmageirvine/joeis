package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A156688 The total number of distinct Pythagorean triples with an area numerically equal to n times their perimeters.
 * @author Gregory Morse
 */
public class A156688 extends LambdaSequence {

  /** Construct the sequence. */
  public A156688() {
    super(1, n -> {
      final Q value = new Q(Functions.SIGMA0.z(Z.valueOf(8).multiply(n).multiply(n)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
