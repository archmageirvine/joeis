package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A095862 Numbers whose number of decimal digits and number of divisors are equal.
 * @author Gregory Morse
 */
public class A095862 extends FilterSequence {

  /** Construct the sequence. */
  public A095862() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(10, n))).equals(Functions.SIGMA.z(0, n)));
  }
}
