package irvine.oeis.a169;

import irvine.oeis.CarrylessDigitVariants;
import irvine.oeis.LambdaSequence;

/**
 * A169910
 * @author Gregory Morse
 */
public class A169910 extends LambdaSequence {

  /** Construct the sequence. */
  public A169910() {
    super(0, n -> CarrylessDigitVariants.doubled(n, CarrylessDigitVariants::root));
  }
}
