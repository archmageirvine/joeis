package irvine.oeis.a134;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A134206 a(n) = A134205(n)/n.
 * @author Gregory Morse
 */
public class A134206 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A134206() {
    super(1, new A134205(), (n, v) -> v.divide(n));
  }
}
