package irvine.oeis.a387;

import irvine.oeis.PartialSumSequence;

/**
 * A387424 Partial sums of A387423.
 * @author Gregory Morse
 */
public class A387424 extends PartialSumSequence {

  /** Construct the sequence. */
  public A387424() {
    super(1, new A387423());
  }
}
