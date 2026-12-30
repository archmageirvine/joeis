package irvine.oeis.a387;

import irvine.oeis.PartialSumSequence;

/**
 * A387407 Partial sums of A387422, where A387422 is the length of the maximal common prefix of the binary expansions of n and sigma(n).
 * @author Gregory Morse
 */
public class A387407 extends PartialSumSequence {

  /** Construct the sequence. */
  public A387407() {
    super(1, new A387422());
  }
}
