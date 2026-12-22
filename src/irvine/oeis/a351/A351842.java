package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A351842 Numbers whose sum of digits and number of proper divisors are equal.
 * @author Gregory Morse
 */
public class A351842 extends FilterSequence {

  /** Construct the sequence. */
  public A351842() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.DIGIT_SUM.z(10, n).equals(Functions.SIGMA0.z(n).subtract(1)));
  }
}
