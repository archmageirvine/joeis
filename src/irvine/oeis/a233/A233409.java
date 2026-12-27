package irvine.oeis.a233;

import irvine.oeis.a375.A375497;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A233409 Squares with squarefree neighbors.
 * @author Gregory Morse
 */
public class A233409 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A233409() {
    super(1, new A375497(), v -> v.square().multiply(4));
  }
}
