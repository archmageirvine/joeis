package irvine.oeis.a169;

import irvine.oeis.CarrylessDigitVariants;
import irvine.oeis.LambdaSequence;

/**
 * A169917 Squares in carryless arithmetic mod 10 with addition and multiplication of digits both defined to be multiplication mod 10.
 * @author Gregory Morse
 */
public class A169917 extends LambdaSequence {

  /** Construct the sequence. */
  public A169917() {
    super(0, n -> CarrylessDigitVariants.square(n, (x, y) -> x * y % 10, (x, y) -> x * y % 10));
  }
}
