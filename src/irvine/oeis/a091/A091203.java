package irvine.oeis.a091;

import irvine.oeis.BinaryFactorBijection;

/**
 * A091203 Factorization-preserving isomorphism from binary codes of GF(2) polynomials to integers.
 * @author Gregory Morse
 */
public class A091203 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A091203() {
    super(false, Rule.RANK);
  }
}
