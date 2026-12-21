package irvine.oeis.a374;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A374321 Number of partitions of [n] such that the number of blocks of size k is zero or equals k for every k.
 * @author Gregory Morse
 */
public class A374321 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A374321() {
    super(1, false, (k, j) -> j.equals(k));
  }
}
