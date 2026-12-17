package irvine.oeis.a176;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A176689 Prime factors of 2^128 - 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A176689 extends FiniteSequence {

  /** Construct the sequence. */
  public A176689() {
    super(1, FINITE, Jaguar.factor(Z.ONE.shiftLeft(128).subtract(1)).toZArray());
  }
}
