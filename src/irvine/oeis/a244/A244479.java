package irvine.oeis.a244;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A244479 A244478(n)/2.
 * @author Gregory Morse
 */
public class A244479 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A244479() {
    super(0, new A244478(), k -> k.divide2());
  }
}
