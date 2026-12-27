package irvine.oeis.a219;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A219655 Greatest inverse of A219652; a(n) = maximal i such that A219652(i) = n.
 * @author Gregory Morse
 */
public class A219655 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A219655() {
    super(0, new A219653().skip(1), v -> v.subtract(1));
  }
}
