package irvine.oeis.a194;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A194444 D-toothpick sequence of the second kind in the first quadrant.
 * @author Gregory Morse
 */
public class A194444 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A194444() {
    super(0, new A194434(), v -> v.divide(4));
  }
}
