package irvine.oeis.a375;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A375517 a(n) = A375516(n)/n.
 * @author Gregory Morse
 */
public class A375517 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A375517() {
    super(1, new A375516().skip(), (n, d) -> d.divide(n));
  }
}
