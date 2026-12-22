package irvine.oeis.a232;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A232626 Degree of the algebraic number 2*sin(4*Pi/n).
 * @author Gregory Morse
 */
public class A232626 extends LambdaSequence {

  /** Construct the sequence. */
  public A232626() {
    super(1, n -> {
      final Z k = new Q(Z.valueOf(n).subtract(8), Z.TWO.multiply(n)).den();
      final Q value = k.equals(Z.valueOf(1)) ? new Q(Z.valueOf(1)) : new Q(Functions.PHI.z(k.multiply(2)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
