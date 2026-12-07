package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A383303 Numbers k such that A276086(A276086(k)) is a multiple of A276086(A003415(k)), where A003415 is the arithmetic derivative, and A276086 is the primorial base exp-function.
 * arithmetic derivative, and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A383303 extends FilterSequence {

  /** Construct the sequence. */
  public A383303() {
    super(1, new A001477(), n -> PrimorialDigitArithmetic.divides(Functions.PRIMORIAL_BASE_EXP.z(n), Functions.ARD.z(n)));
  }
}
