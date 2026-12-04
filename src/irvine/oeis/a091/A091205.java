package irvine.oeis.a091;

import irvine.oeis.BinaryFactorBijection;

/**
 * A091205 Factorization and index-recursion preserving isomorphism from binary codes of GF(2) polynomials to integers.
 * integers.
 * @author Gregory Morse
 */
public class A091205 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A091205() {
    super(false, Rule.RECURSIVE_RANK);
  }
}
