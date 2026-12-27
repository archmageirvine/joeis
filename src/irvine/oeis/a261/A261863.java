package irvine.oeis.a261;

import irvine.oeis.a143.A143480;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A261863 a(n) = A143480(n)/n.
 * @author Gregory Morse
 */
public class A261863 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A261863() {
    super(1, new A143480(), (n, v) -> v.divide(n.longValue()));
  }
}
