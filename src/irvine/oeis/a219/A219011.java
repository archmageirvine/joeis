package irvine.oeis.a219;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A219011 Denominators in a product expansion for sqrt(5).
 * @author Georg Fischer, Gregory Morse
 */
public class A219011 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A219011() {
    super(new A219010(), k -> k.square().subtract(k).subtract(1));
  }
}
