package irvine.oeis.a249;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A249050 Number of integers at least 2 below the maximum of the first n terms of A247665 that are absent from
 * those terms.
 * @author Gregory Morse
 */
public class A249050 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A249050() {
    super(1, new A249049().skip(), k -> k.subtract(1));
  }
}
