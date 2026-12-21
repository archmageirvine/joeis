package irvine.oeis.a374;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A374262 Number of permutations of [n] such that the number of cycles of length k is a multiple of k for every k.
 * @author Gregory Morse
 */
public class A374262 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A374262() {
    super(1, true, (k, j) -> j % k == 0);
  }
}
