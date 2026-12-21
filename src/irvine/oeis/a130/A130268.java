package irvine.oeis.a130;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A130268 Number of degree-2n permutations such that number of cycles of size k is even (or zero) for every k.
 * @author Gregory Morse
 */
public class A130268 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A130268() {
    super(2, true, (k, j) -> (j & 1) == 0);
  }
}
