package irvine.oeis.a106;

import irvine.oeis.BinaryFactorBijection;

/**
 * A106445 Exponent-recursed cross-domain bijection from GF(2)[X] to N. Variant of A091203 and A106443.
 * @author Gregory Morse
 */
public class A106445 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A106445() {
    super(false, Rule.EXPONENT);
  }
}
