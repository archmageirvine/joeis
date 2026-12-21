package irvine.oeis.a295;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A295514 a(n) = 2^bil(n) - bil(n) where bil(0) = 0 and bil(n) = floor(log_2(n)) + 1 for n &gt; 0.
 * @author Gregory Morse
 */
public class A295514 extends LambdaSequence {

  /** Construct the sequence. */
  public A295514() {
    super(0, n -> {
      final Q value = new Q(Z.valueOf(2)).pow(Math.max(1, Functions.DIGIT_LENGTH.i(2, Z.valueOf(n)))).subtract(Math.max(1,
        Functions.DIGIT_LENGTH.i(2, Z.valueOf(n))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
