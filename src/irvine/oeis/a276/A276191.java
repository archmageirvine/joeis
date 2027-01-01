package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A276191 Sum of the squares of the digits of the base-5 representation of n.
 * @author Gregory Morse
 */
public class A276191 extends LambdaSequence {

  /** Construct the sequence. */
  public A276191() {
    super(0, n -> Functions.DIGIT_SUM_SQUARES.z(5, n));
  }
}
