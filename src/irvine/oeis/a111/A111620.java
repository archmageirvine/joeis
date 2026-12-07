package irvine.oeis.a111;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111620 a(n) = A111619(n)/n.
 * @author Gregory Morse
 */
public class A111620 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A111620() {
    super(1, new A111619(), (n, v) -> v.divide(n));
  }
}
