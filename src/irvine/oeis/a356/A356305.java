package irvine.oeis.a356;

import irvine.math.function.PrimorialDigitArithmetic;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356305 The least k &gt;= 0 such that A003415(n) and A276086(n-k) are relatively prime, where A003415 is the arithmetic derivative, and A276086 is the primorial base exp-function.
 * arithmetic derivative, and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A356305 extends LambdaSequence {

  /** Construct the sequence. */
  public A356305() {
    super(0, n -> PrimorialDigitArithmetic.coprimeDistance(Z.valueOf(n), false));
  }
}
