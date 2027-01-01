package irvine.oeis.a368;

import irvine.oeis.PartialSumSequence;

/**
 * A368993 Doudna-gram for A336547; Partial sums of A368992.
 * @author Gregory Morse
 */
public class A368993 extends PartialSumSequence {

  /** Construct the sequence. */
  public A368993() {
    super(0, new A368992());
  }
}
