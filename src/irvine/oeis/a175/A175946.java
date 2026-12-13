package irvine.oeis.a175;

import irvine.oeis.base.BinaryRunPermutationSequence;

/**
 * A175946 List the run lengths of n's binary runs of zeros, then interpret this list as lengths of runs of alternating ones and zeros in binary.
 * @author Gregory Morse
 */
public class A175946 extends BinaryRunPermutationSequence {

  /** Construct the sequence. */
  public A175946() {
    super(1, Mode.KEEP_ZEROS);
  }
}
