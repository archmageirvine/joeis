package irvine.oeis.a251;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251536 A098548(2n)/2.
 * @author Gregory Morse
 */
public class A251536 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251536() {
    super(1, new A251535(), v -> v.add(1).divide2());
  }
}
