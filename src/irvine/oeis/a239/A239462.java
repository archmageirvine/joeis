package irvine.oeis.a239;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A239462 A239459(n) / n.
 * @author Gregory Morse
 */
public class A239462 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A239462() {
    super(1, new A239459(), (n, v) -> v.divide(n.longValue()));
  }
}
