package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A383300 Numbers k such that primorial base expansion of k has the primorial base expansion of k' as its suffix, where k' stands for the arithmetic derivative of k (A003415).
 * where k' stands for the arithmetic derivative of k (A003415).
 * @author Gregory Morse
 */
public class A383300 extends FilterSequence {

  /** Construct the sequence. */
  public A383300() {
    super(1, new A001477(), n -> PrimorialDigitArithmetic.hasSuffix(n, Functions.ARD.z(n)));
  }
}
