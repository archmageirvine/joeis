package irvine.oeis.a246;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A246162 Permutation of natural numbers: a(1) = 1, a(A000069(n)) = A014580(a(n-1)), a(A001969(n)) = A091242(a(n-1)), where A000069 and A001969 are the odious and evil numbers, and A014580 resp. A091242 are the binary coded irreducible resp. reducible polynomials over GF(2).
 * A091242(a(n-1)), where A000069 and A001969 are the odious and evil numbers, and A014580 resp. A091242 are the
 * binary coded irreducible resp. reducible polynomials over GF(2).
 * @author Gregory Morse
 */
public class A246162 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A246162() {
    super(1, Alphabet.POPCOUNT, Alphabet.POLYNOMIAL);
  }
}
