package irvine.oeis.a112;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112058 Mean of A112056 and A112057.
 * @author Gregory Morse
 */
public class A112058 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A112058() {
    super(1, new A112054(), k -> k.multiply(4));
  }
}
