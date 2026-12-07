package irvine.oeis.a246;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A246207 Permutation of nonnegative integers: a(0) = 0, a(1) = 1, a(2n) = A117968(a(n)), a(2n+1) = A117967(1+a(n)).
 * A117967(1+a(n)).
 * @author Gregory Morse
 */
public class A246207 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A246207() {
    super(0, Alphabet.PARITY, Alphabet.TERNARY);
  }
}
