package irvine.oeis.a169;

import irvine.oeis.CarrylessDigitVariants;
import irvine.oeis.LambdaSequence;

/**
 * A169908 a(n) = n*n in carryless digital root arithmetic in base 10.
 * @author Gregory Morse
 */
public class A169908 extends LambdaSequence {

  /** Construct the sequence. */
  public A169908() {
    super(0, n -> CarrylessDigitVariants.square(n,
      (x, y) -> CarrylessDigitVariants.root(x * y), (x, y) -> CarrylessDigitVariants.root(x + y)));
  }
}
