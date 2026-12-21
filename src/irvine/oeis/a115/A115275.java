package irvine.oeis.a115;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A115275 Number of partitions of {1,...,n} into blocks such that no block size is repeated more than 3 times.
 * @author Gregory Morse
 */
public class A115275 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A115275() {
    super(1, false, (k, j) -> j <= 3);
  }
}
