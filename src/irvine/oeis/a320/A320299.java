package irvine.oeis.a320;

import irvine.oeis.transform.SingleTransformSequence;

/**
 * A320299 Lengths of runs of consecutive zeros in binary expansion of Pi.
 * @author Gregory Morse
 */
public class A320299 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A320299() {
    super(1, (a, n) -> a.subtract(1), new A320298());
  }
}
