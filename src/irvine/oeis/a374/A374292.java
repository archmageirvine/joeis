package irvine.oeis.a374;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A374292 Number of permutations of [n] such that the number of cycles of length k is zero or a divisor of k for every k.
 * @author Gregory Morse
 */
public class A374292 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A374292() {
    super(1, true, (k, j) -> k % j == 0);
  }
}
