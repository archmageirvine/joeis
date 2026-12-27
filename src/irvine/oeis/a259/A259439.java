package irvine.oeis.a259;

import irvine.oeis.a143.A143482;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A259439 a(n) = A143482(n)/n.
 * @author Gregory Morse
 */
public class A259439 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A259439() {
    super(1, new A143482(), (n, v) -> v.divide(n.longValue()));
  }
}
