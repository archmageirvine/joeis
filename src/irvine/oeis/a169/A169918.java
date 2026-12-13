package irvine.oeis.a169;

import irvine.oeis.CarrylessDigitVariants;
import irvine.oeis.LambdaSequence;

/**
 * A169918 Squares in carryless arithmetic mod 10 with addition of digits defined to be multiplication mod 10 and multiplication of digits defined to be addition mod 10.
 * @author Gregory Morse
 */
public class A169918 extends LambdaSequence {

  /** Construct the sequence. */
  public A169918() {
    super(0, n -> CarrylessDigitVariants.square(n, (x, y) -> (x + y) % 10, (x, y) -> x * y % 10));
  }
}
