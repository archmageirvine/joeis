package irvine.oeis.a387;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a001.A001113;

/**
 * A387472 Numbers k such that the sum of the first k digits of e is divisible by k.
 * @author Gregory Morse
 */
public class A387472 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A387472() {
    super(1, 1, new PartialSumSequence(1, new A001113()), (n, v) -> v.mod(n) == 0);
  }
}
