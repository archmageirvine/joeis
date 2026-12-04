package irvine.oeis.a252;

import irvine.oeis.transform.PrimeShiftPermutation;
import irvine.oeis.transform.PrimeShiftPermutations;

/**
 * A252752 Inverse permutation to sequence A246278 when it is considered as a permutation of natural numbers (with assumption that a(1) = 1).
 * assumption that a(1) = 1).
 * @author Gregory Morse
 */
public class A252752 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A252752() {
    super(PrimeShiftPermutations::inverse);
  }
}
