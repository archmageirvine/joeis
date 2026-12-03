package irvine.oeis.a106;

import irvine.oeis.BinaryFactorBijection;

/**
 * A106443 Exponent-recursed cross-domain bijection from GF(2)[X] to N. Position of A106456(n) in A075166.
 * @author Gregory Morse
 */
public class A106443 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A106443() {
    super(false, Rule.SHIFTED_EXPONENT);
  }
}
