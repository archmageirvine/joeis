package irvine.oeis.a245;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A245702 Permutation of natural numbers: a(1) = 1, a(2n) = A014580(a(n)), a(2n+1) = A091242(a(n)), where A014580(n) = binary code for n-th irreducible polynomial over GF(2) and A091242(n) = binary code for n-th reducible polynomial over GF(2).
 * A014580(n) = binary code for n-th irreducible polynomial over GF(2) and A091242(n) = binary code for n-th
 * reducible polynomial over GF(2).
 * @author Gregory Morse
 */
public class A245702 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A245702() {
    super(1, Alphabet.PARITY, Alphabet.POLYNOMIAL);
  }
}
