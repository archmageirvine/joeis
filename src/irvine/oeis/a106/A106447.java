package irvine.oeis.a106;

import irvine.oeis.BinaryFactorBijection;

/**
 * A106447 Doubly-recursed cross-domain bijection from GF(2)[X] to N. Variant of A091205 and A106445.
 * @author Gregory Morse
 */
public class A106447 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A106447() {
    super(false, Rule.BOTH);
  }
}
