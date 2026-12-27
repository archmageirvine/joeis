package irvine.oeis.a278;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278519 a(n) = largest k for which A260731(k) = n.
 * @author Gregory Morse
 */
public class A278519 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A278519() {
    super(0, new A278517().skip(1), v -> v.subtract(1));
  }
}
