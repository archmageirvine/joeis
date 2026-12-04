package irvine.oeis.a400;

import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.a003.A003415;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A400267 The fourth least significant digit of n' [the arithmetic derivative of n, A003415] in the primorial base, A049345.
 * A049345.
 * @author Gregory Morse
 */
public class A400267 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A400267() {
    super(0, new A003415(), v -> PrimorialDigitArithmetic.digit(v, 3));
  }
}
