package irvine.oeis.a246;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A246161 Permutation of positive integers: a(1) = 1, a(A014580(n)) = A000069(1+a(n)), a(A091242(n)) = A001969(1+a(n)), where A000069 and A001969 are the odious and evil numbers, and A014580 resp. A091242 are the binary coded irreducible resp. reducible polynomials over GF(2).
 * A001969(1+a(n)), where A000069 and A001969 are the odious and evil numbers, and A014580 resp. A091242 are the
 * binary coded irreducible resp. reducible polynomials over GF(2).
 * @author Gregory Morse
 */
public class A246161 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A246161() {
    super(1, Alphabet.POLYNOMIAL, Alphabet.POPCOUNT);
  }
}
