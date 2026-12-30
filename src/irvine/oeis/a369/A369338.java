package irvine.oeis.a369;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A369338 Sum of all the numbers less than each divisor d of n that do not divide d.
 * @author Gregory Morse
 */
public class A369338 extends LambdaSequence {

  /** Construct the sequence. */
  public A369338() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        sum = sum.add(Functions.TRIANGULAR.z(d).subtract(Functions.SIGMA1.z(d)));
      }
      return sum;
    });
  }
}
