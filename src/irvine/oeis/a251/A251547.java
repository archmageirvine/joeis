package irvine.oeis.a251;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251547 A251546(n)/2.
 * @author Gregory Morse
 */
public class A251547 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251547() {
    super(1, new A251546(), k -> k.divide2());
  }
}
