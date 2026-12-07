package irvine.oeis.a246;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A246202 Permutation of natural numbers: a(1) = 1, a(2n) = A091242(a(n)), a(2n+1) = A014580(a(n)), where A091242(n) = binary code for n-th reducible polynomial over GF(2) and A014580(n) = binary code for n-th irreducible polynomial over GF(2).
 * A091242(n) = binary code for n-th reducible polynomial over GF(2) and A014580(n) = binary code for n-th
 * irreducible polynomial over GF(2).
 * @author Gregory Morse
 */
public class A246202 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A246202() {
    super(1, Alphabet.SWAPPED_PARITY, Alphabet.POLYNOMIAL);
  }
}
