package irvine.oeis.a246;

import irvine.oeis.transform.PrimeShiftPermutation;
import irvine.oeis.transform.PrimeShiftPermutations;

/**
 * A246677 Permutation of natural numbers: a(1) = 1, a(2n) = A000079(A055396(2n+1)-1) * ((2*A246277(2n+1))-1), a(2n+1) = 1 + 2*a(n).
 * a(2n+1) = 1 + 2*a(n).
 * @author Gregory Morse
 */
public class A246677 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A246677() {
    super(PrimeShiftPermutations::inverseOnEven);
  }
}
