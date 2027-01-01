package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A157035 Largest prime with 2^n digits.
 * @author Gregory Morse
 */
public class A157035 extends LambdaSequence {

  /** Construct the sequence. */
  public A157035() {
    super(0, n -> Functions.PREV_PRIME.z(Z.TEN.pow(Z.ONE.shiftLeft(n).longValueExact())));
  }
}
