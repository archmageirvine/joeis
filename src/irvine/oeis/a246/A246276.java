package irvine.oeis.a246;

import irvine.oeis.transform.PrimeShiftPermutation;
import irvine.oeis.transform.PrimeShiftPermutations;

/**
 * A246276 Inverse of A246275 considered as a permutation of natural numbers.
 * @author Gregory Morse
 */
public class A246276 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A246276() {
    super(n -> PrimeShiftPermutations.inverse(n.add(1)).subtract(1));
  }
}
