package irvine.oeis.a377;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A377712 a(n) is the least divisor of n with as many decimal digits as n.
 * @author Gregory Morse
 */
public class A377712 extends LambdaSequence {

  /** Construct the sequence. */
  public A377712() {
    super(1, n -> {
      final long len = Functions.DIGIT_LENGTH.l(n);
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        if (Functions.DIGIT_LENGTH.l(d) == len) {
          return d;
        }
      }
      throw new IllegalStateException();
    });
  }
}
