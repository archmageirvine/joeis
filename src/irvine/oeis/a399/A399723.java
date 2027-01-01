package irvine.oeis.a399;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A399723 a(n) is the greatest k &lt;= n such that k divides sigma(n), where sigma = A000203.
 * @author Gregory Morse
 */
public class A399723 extends LambdaSequence {

  /** Construct the sequence. */
  public A399723() {
    super(1, n -> {
      Z max = Z.ONE;
      for (final Z d : Jaguar.factor(Functions.SIGMA1.z(n)).divisors()) {
        if (d.compareTo(n) <= 0) {
          max = max.max(d);
        }
      }
      return max;
    });
  }
}
