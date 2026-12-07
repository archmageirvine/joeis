package irvine.oeis.a388;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A388280 Numbers k for which the sum of k and sigma(k)-k does not generate any carries when done in the primorial base (A049345).
 * base (A049345).
 * @author Gregory Morse
 */
public class A388280 extends FilterSequence {

  /** Construct the sequence. */
  public A388280() {
    super(1, new A000027(), n -> PrimorialDigitArithmetic.carryFree(n, Functions.SIGMA1.z(n).subtract(n)));
  }
}
