package irvine.oeis.a106;

import irvine.oeis.BinaryFactorBijection;

/**
 * A106446 Doubly-recursed cross-domain bijection from N to GF(2)[X]. Variant of A091204 and A106444.
 * @author Gregory Morse
 */
public class A106446 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A106446() {
    super(true, Rule.BOTH);
  }
}
