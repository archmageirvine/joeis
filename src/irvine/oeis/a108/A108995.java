package irvine.oeis.a108;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A108995 a(n) = A108994(n)*2/(n+2) for n&gt;=0.
 * @author Gregory Morse
 */
public class A108995 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A108995() {
    super(0, new A108994(), (n, t) -> t.multiply2().divide(n + 2));
  }
}
