package irvine.oeis.a235;

import irvine.oeis.BinaryFactorBijection;

/**
 * A235042 Factorization-preserving bijection from GF(2)[X]-polynomials to nonnegative integers, version which fixes the elements that are irreducible in both semirings.
 * the elements that are irreducible in both semirings.
 * @author Gregory Morse
 */
public class A235042 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A235042() {
    super(false, Rule.COMMON);
  }
}
