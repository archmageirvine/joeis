package irvine.oeis.a276;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A276959 Sum of squares of digits in all divisors of n.
 * @author Gregory Morse
 */
public class A276959 extends LambdaSequence {

  /** Construct the sequence. */
  public A276959() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        sum = sum.add(Functions.DIGIT_SUM_SQUARES.z(d));
      }
      return sum;
    });
  }
}
