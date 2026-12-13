package irvine.oeis.a166;

import irvine.oeis.base.BinaryRunPermutationSequence;

/**
 * A166166 Write n in binary with each run (of either digit b) of the k-th longest distinct run-length replaced with a run of digit b of a length equal to that of the k-th shortest distinct run-length. Convert back to decimal for a(n). (See comment.).
 * @author Gregory Morse
 */
public class A166166 extends BinaryRunPermutationSequence {

  /** Construct the sequence. */
  public A166166() {
    super(0, Mode.REVERSE_RANKS);
  }
}
