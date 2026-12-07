package irvine.oeis.a106;

import irvine.oeis.BinaryFactorBijection;

/**
 * A106444 Exponent-recursed cross-domain bijection from N to GF(2)[X]. Variant of A091202 and A106442.
 * @author Gregory Morse
 */
public class A106444 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A106444() {
    super(true, Rule.EXPONENT);
  }
}
