package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A276190 Sum of the squares of the digits of the base-4 representation of n.
 * @author Gregory Morse
 */
public class A276190 extends LambdaSequence {

  /** Construct the sequence. */
  public A276190() {
    super(0, n -> Functions.DIGIT_SUM_SQUARES.z(4, n));
  }
}
