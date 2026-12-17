package irvine.oeis.a219;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A219013 Denominators in a product expansion for sqrt(3).
 * @author Georg Fischer, Gregory Morse
 */
public class A219013 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A219013() {
    super(new A219012(), k -> k.square().subtract(k).subtract(1));
  }
}
