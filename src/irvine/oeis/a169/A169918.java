package irvine.oeis.a169;

import irvine.oeis.CarrylessDigitVariants;
import irvine.oeis.LambdaSequence;

/**
 * A169918
 * @author Gregory Morse
 */
public class A169918 extends LambdaSequence {

  /** Construct the sequence. */
  public A169918() {
    super(0, n -> CarrylessDigitVariants.square(n, (x, y) -> (x + y) % 10, (x, y) -> x * y % 10));
  }
}
