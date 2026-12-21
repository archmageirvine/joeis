package irvine.oeis.a114;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A114917 Number of partitions of {1,..,n} in which no part of a given size occurs just once.
 * @author Gregory Morse
 */
public class A114917 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A114917() {
    super(1, false, (k, j) -> j != 1);
  }
}
