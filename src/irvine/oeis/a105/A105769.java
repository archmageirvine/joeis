package irvine.oeis.a105;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A105769 a(n) = A105658(n)/k, where k=n if n is odd, else k=n/2.
 * @author Gregory Morse
 */
public class A105769 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A105769() {
    super(1, new A105658().skip(1), (k, v) -> v.divide((k & 1) == 0 ? k / 2 : k));
  }
}
