package irvine.oeis.a400;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A400827 Numbers m such that the locations of nonzero digits in the primorial base representations (A049345) of m and m' are equal, where m' is the arithmetic derivative of m, A003415.
 * and m' are equal, where m' is the arithmetic derivative of m, A003415.
 * @author Gregory Morse
 */
public class A400827 extends FilterSequence {

  /** Construct the sequence. */
  public A400827() {
    super(1, new A000027(), n -> PrimorialDigitArithmetic.support(n).equals(PrimorialDigitArithmetic.support(Functions.ARD.z(n))));
  }
}
