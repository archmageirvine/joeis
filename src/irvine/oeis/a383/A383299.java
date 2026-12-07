package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A383299 Numbers k such that A276086(k) is a multiple of A276086(A003415(k)), where A003415 is the arithmetic derivative, and A276086 is the primorial base exp-function.
 * derivative, and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A383299 extends FilterSequence {

  /** Construct the sequence. */
  public A383299() {
    super(1, new A001477(), n -> PrimorialDigitArithmetic.divides(n, Functions.ARD.z(n)));
  }
}
