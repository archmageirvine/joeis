package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A328232 Numbers whose arithmetic derivative (A003415) is a primorial number, including cases where it is the first primorial, A002110(0) = 1.
 * first primorial, A002110(0) = 1.
 * @author Gregory Morse
 */
public class A328232 extends FilterSequence {

  /** Construct the sequence. */
  public A328232() {
    super(1, new A000027(), n -> PrimorialDigitArithmetic.isPrimorial(Functions.ARD.z(n), true));
  }
}
