package irvine.oeis.a246;

import irvine.oeis.PrimeShiftPermutation;

/**
 * A246376 Permutation of natural numbers: a(1) = 1, a(2n) = 2 * a(n), a(2n-1) = 1 + (2 * a(A064989(2n-1)-1)).
 * @author Gregory Morse
 */
public class A246376 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A246376() {
    super(false, false);
  }
}
