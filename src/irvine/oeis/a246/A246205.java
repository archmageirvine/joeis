package irvine.oeis.a246;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A246205 Permutation of natural numbers: a(1) = 1, a(A014580(n)) = A117968(a(n)), a(A091242(n)) = A117967(1+a(n)), where A117967 and A117968 give positive and negative parts of inverse of balanced ternary enumeration of integers, and A014580 resp. A091242 are the binary coded irreducible resp. reducible polynomials over GF(2).
 * where A117967 and A117968 give positive and negative parts of inverse of balanced ternary enumeration of
 * integers, and A014580 resp. A091242 are the binary coded irreducible resp. reducible polynomials over GF(2).
 * @author Gregory Morse
 */
public class A246205 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A246205() {
    super(1, Alphabet.POLYNOMIAL, Alphabet.TERNARY);
  }
}
