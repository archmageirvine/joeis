package irvine.oeis.a091;

import irvine.oeis.BinaryFactorBijection;

/**
 * A091202 Factorization-preserving isomorphism from nonnegative integers to binary codes for polynomials over GF(2).
 * GF(2).
 * @author Gregory Morse
 */
public class A091202 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A091202() {
    super(true, Rule.RANK);
  }
}
