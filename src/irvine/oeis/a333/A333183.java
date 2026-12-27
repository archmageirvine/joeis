package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartialSumSequence;

/**
 * A333183 Number of digits in concatenation of first n positive even integers.
 * @author Gregory Morse
 */
public class A333183 extends PartialSumSequence {

  /** Construct the sequence. */
  public A333183() {
    super(1, new LambdaSequence(1, n -> Functions.DIGIT_LENGTH.z(2 * n)));
  }
}
