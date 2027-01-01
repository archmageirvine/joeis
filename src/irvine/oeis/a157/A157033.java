package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A157033 Smallest prime with 2^n digits.
 * @author Gregory Morse
 */
public class A157033 extends LambdaSequence {

  /** Construct the sequence. */
  public A157033() {
    super(0, n -> Functions.NEXT_PRIME.z(Z.TEN.pow(Z.ONE.shiftLeft(n).longValueExact() - 1)));
  }
}
