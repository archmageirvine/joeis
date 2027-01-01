package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A113010 {Number of digits of n} raised to the power of {the sum of the digits of n}.
 * @author Gregory Morse
 */
public class A113010 extends LambdaSequence {

  /** Construct the sequence. */
  public A113010() {
    super(0, n -> Functions.DIGIT_LENGTH.z(n).pow(Functions.DIGIT_SUM.i(n)));
  }
}
