package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A113009 {Sum of the digits of n} raised to the power {number of digits of n}.
 * @author Gregory Morse
 */
public class A113009 extends LambdaSequence {

  /** Construct the sequence. */
  public A113009() {
    super(0, n -> Functions.DIGIT_SUM.z(n).pow(Functions.DIGIT_LENGTH.i(n)));
  }
}
