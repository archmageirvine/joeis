package irvine.oeis.a130;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A130219 Number of partitions of 2n-set in which number of blocks of size k is even (or zero) for every k.
 * @author Gregory Morse
 */
public class A130219 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A130219() {
    super(2, false, (k, j) -> (j & 1) == 0);
  }
}
