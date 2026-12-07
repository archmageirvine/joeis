package irvine.oeis.a235;

import irvine.oeis.BinaryFactorBijection;

/**
 * A235041 Factorization-preserving bijection from nonnegative integers to GF(2)[X]-polynomials, version which fixes the elements that are irreducible in both semirings.
 * the elements that are irreducible in both semirings.
 * @author Gregory Morse
 */
public class A235041 extends BinaryFactorBijection {

  /** Construct the sequence. */
  public A235041() {
    super(true, Rule.COMMON);
  }
}
