package irvine.oeis.a372;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A372579 Number of permutations of [n] such that the number of cycles of length k is zero or equals k for every k.
 * @author Gregory Morse
 */
public class A372579 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A372579() {
    super(1, true, (k, j) -> j.equals(k));
  }
}
