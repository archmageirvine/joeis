package irvine.oeis.a378;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378650 a(n) = A378647(n) - n.
 * @author Gregory Morse
 */
public class A378650 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A378650() {
    super(1, new A378647(), (n, v) -> v.subtract(n));
  }
}
