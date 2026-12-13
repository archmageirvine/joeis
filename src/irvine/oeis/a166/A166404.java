package irvine.oeis.a166;

import irvine.oeis.base.BinaryRunPermutationSequence;

/**
 * A166404 Self-inverse permutation of natural numbers obtained by exchanging the run lengths of adjacent runs of ones and zeros in the binary expansion of n, starting from the most significant run of 1's. (See the example lines).
 * @author Gregory Morse
 */
public class A166404 extends BinaryRunPermutationSequence {

  /** Construct the sequence. */
  public A166404() {
    super(0, Mode.EXCHANGE);
  }
}
