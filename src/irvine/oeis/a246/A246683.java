package irvine.oeis.a246;

import irvine.oeis.transform.PrimeShiftPermutation;
import irvine.oeis.transform.PrimeShiftPermutations;

/**
 * A246683 Permutation of natural numbers: a(1) = 1, a(n) = A000079(A055396(n+1)-1) * ((2*a(A246277(n+1))) - 1).
 * @author Gregory Morse
 */
public class A246683 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A246683() {
    super(PrimeShiftPermutations::inverseCaves);
  }
}
