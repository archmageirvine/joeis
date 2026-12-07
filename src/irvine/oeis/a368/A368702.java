package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A368702 Numbers whose second arithmetic derivative (A068346) is a primorial number (A002110) &gt; 1.
 * @author Gregory Morse
 */
public class A368702 extends FilterSequence {

  /** Construct the sequence. */
  public A368702() {
    super(1, new A000027(), n -> PrimorialDigitArithmetic.isPrimorial(Functions.ARD.z(Functions.ARD.z(n)), false));
  }
}
