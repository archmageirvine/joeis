package irvine.oeis.a130;

import irvine.oeis.partition.LabelledMultiplicitySequence;

/**
 * A130263 Number of degree-n permutations such that number of cycles of size k is odd (or zero) for every k.
 * @author Gregory Morse
 */
public class A130263 extends LabelledMultiplicitySequence {

  /** Construct the sequence. */
  public A130263() {
    super(1, true, (k, j) -> (j & 1) != 0);
  }
}
