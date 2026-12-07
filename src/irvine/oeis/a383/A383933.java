package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A383933 Numbers k such that primorial base expansion of A276086(k) has the primorial base expansion of A003415(k) as its suffix, where A003415 is the arithmetic derivative, and A276086 is the primorial base exp-function.
 * as its suffix, where A003415 is the arithmetic derivative, and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A383933 extends FilterSequence {

  /** Construct the sequence. */
  public A383933() {
    super(1, new A001477(), n -> PrimorialDigitArithmetic.hasSuffix(Functions.PRIMORIAL_BASE_EXP.z(n), Functions.ARD.z(n)));
  }
}
