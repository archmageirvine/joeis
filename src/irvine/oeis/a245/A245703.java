package irvine.oeis.a245;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A245703 Permutation of natural numbers: a(1) = 1, a(p_n) = A014580(a(n)), a(c_n) = A091242(a(n)), where p_n = n-th prime, c_n = n-th composite number and A014580(n) and A091242(n) are binary codes for n-th irreducible and n-th reducible polynomials over GF(2), respectively.
 * n-th prime, c_n = n-th composite number and A014580(n) and A091242(n) are binary codes for n-th irreducible and
 * n-th reducible polynomials over GF(2), respectively.
 * @author Gregory Morse
 */
public class A245703 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A245703() {
    super(1, Alphabet.PRIME, Alphabet.POLYNOMIAL);
  }
}
