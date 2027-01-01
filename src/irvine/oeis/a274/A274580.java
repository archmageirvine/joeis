package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A274580 Digital difference of n: the most significant decimal digit of n minus the sum of the other digits.
 * @author Gregory Morse
 */
public class A274580 extends LambdaSequence {

  /** Construct the sequence. */
  public A274580() {
    super(1, n -> Functions.LEADING_DIGIT.z(n).multiply2().subtract(Functions.DIGIT_SUM.z(n)));
  }
}
