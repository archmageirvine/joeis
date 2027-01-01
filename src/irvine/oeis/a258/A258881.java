package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A258881 a(n) = n + the sum of the squared digits of n.
 * @author Gregory Morse
 */
public class A258881 extends LambdaSequence {

  /** Construct the sequence. */
  public A258881() {
    super(0, n -> Functions.DIGIT_SUM_SQUARES.z(n).add(n));
  }
}
