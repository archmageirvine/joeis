package irvine.oeis.a169;

import irvine.oeis.CarrylessDigitVariants;
import irvine.oeis.LambdaSequence;

/**
 * A169909 a(n) = n+n in carryless arithmetic mod 9 in base 10.
 * @author Gregory Morse
 */
public class A169909 extends LambdaSequence {

  /** Construct the sequence. */
  public A169909() {
    super(0, n -> CarrylessDigitVariants.doubled(n, d -> d % 9));
  }
}
