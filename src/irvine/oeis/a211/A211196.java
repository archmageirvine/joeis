package irvine.oeis.a211;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A211196 a(n) = A211195(n-1)/n for n&gt;=1.
 * @author Gregory Morse
 */
public class A211196 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A211196() {
    super(1, new A211195(), (k, n) -> n.divide(k));
  }
}
