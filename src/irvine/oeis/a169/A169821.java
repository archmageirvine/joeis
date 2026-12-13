package irvine.oeis.a169;

import irvine.oeis.CarrylessDigitVariants;
import irvine.oeis.LambdaSequence;

/**
 * A169821 a(n) = n*n in carryless arithmetic mod 9 in base 10.
 * @author Gregory Morse
 */
public class A169821 extends LambdaSequence {

  /** Construct the sequence. */
  public A169821() {
    super(0, n -> CarrylessDigitVariants.square(n, (x, y) -> x * y % 9, (x, y) -> (x + y) % 9));
  }
}
