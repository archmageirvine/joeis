package irvine.oeis.a387;

import irvine.oeis.PartialSumSequence;

/**
 * A387408 Partial sums of A387412, where A387412(n) is the length of the maximal common prefix of the binary expansions of n and A003961(n).
 * @author Gregory Morse
 */
public class A387408 extends PartialSumSequence {

  /** Construct the sequence. */
  public A387408() {
    super(1, new A387412());
  }
}
