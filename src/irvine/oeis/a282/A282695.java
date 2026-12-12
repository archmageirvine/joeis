package irvine.oeis.a282;

import irvine.oeis.a055.A055265;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A282695 A055265(n) - n.
 * @author Gregory Morse
 */
public class A282695 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A282695() {
    super(1, new A055265(), (n, k) -> k.subtract(n));
  }
}
