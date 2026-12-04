package irvine.oeis.a091;

import irvine.oeis.BinaryFactorBijection;

/**
 * A091204 Factorization and index-recursion preserving isomorphism from nonnegative integers to polynomials over GF(2).
 * GF(2).
 * @author Gregory Morse
 */
public class A091204 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A091204() {
    super(true, Rule.RECURSIVE_RANK);
  }
}
