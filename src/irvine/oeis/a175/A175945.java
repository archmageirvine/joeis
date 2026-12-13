package irvine.oeis.a175;

import irvine.oeis.base.BinaryRunPermutationSequence;

/**
 * A175945 Start with the binary expansion of n; list the lengths of the runs of ones and interpret this list as lengths of runs of alternating ones and zeros in binary.
 * @author Gregory Morse
 */
public class A175945 extends BinaryRunPermutationSequence {

  /** Construct the sequence. */
  public A175945() {
    super(1, Mode.KEEP_ONES);
  }
}
