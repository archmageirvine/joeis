package irvine.oeis.a239;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A239795 a(n) = A239793(n)/2^(3*n).
 * @author Gregory Morse
 */
public class A239795 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A239795() {
    super(0, new A239793(), (n, v) -> v.shiftRight(3L * n));
  }
}
