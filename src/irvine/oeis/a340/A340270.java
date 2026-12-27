package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A340270 a(n) = (n')^A054054(n), where n' is the number resulting from removing the rightmost occurrence of the smallest digit of n, A054054(n).
 * @author Gregory Morse
 */
public class A340270 extends LambdaSequence {

  /** Construct the sequence. */
  public A340270() {
    super(1, n -> DigitEdits.removeRightmostMinimum(n).pow(Functions.DIGIT_MIN.i(10, n)));
  }
}
