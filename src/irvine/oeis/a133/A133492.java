package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A133492 Primorial numbers raised to the power of 2^n (where n is a nonnegative integer), sorted.
 * @author Gregory Morse
 */
public class A133492 extends TwoParameterFormSequence {
  /** Construct the sequence. */
  public A133492() {
    super(1, 1, 0, (k, m) -> Functions.PRIMORIAL_COUNT.z(k).pow(Z.ONE.shiftLeft(m)));
  }
}
