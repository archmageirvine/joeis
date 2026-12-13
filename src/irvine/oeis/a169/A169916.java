package irvine.oeis.a169;

import irvine.oeis.CarrylessDigitVariants;
import irvine.oeis.LambdaSequence;

/**
 * A169916 Squares in carryless arithmetic mod 10 with addition and multiplication of digits both defined to be addition mod 10.
 * @author Gregory Morse
 */
public class A169916 extends LambdaSequence {

  /** Construct the sequence. */
  public A169916() {
    super(0, n -> CarrylessDigitVariants.square(n, (x, y) -> (x + y) % 10, (x, y) -> (x + y) % 10));
  }
}
