package irvine.oeis.a239;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A239464 A239461(n) / n^2.
 * @author Gregory Morse
 */
public class A239464 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A239464() {
    super(1, new A239461(), (n, v) -> v.divide(n.longValue() * n));
  }
}
