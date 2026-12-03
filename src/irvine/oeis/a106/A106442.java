package irvine.oeis.a106;

import irvine.oeis.BinaryFactorBijection;

/**
 * A106442 Exponent-recursed cross-domain bijection from N to GF(2)[X]. Position of A075166(n) in A106456.
 * @author Gregory Morse
 */
public class A106442 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A106442() {
    super(true, Rule.SHIFTED_EXPONENT);
  }
}
