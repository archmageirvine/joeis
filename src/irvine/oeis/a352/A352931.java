package irvine.oeis.a352;

import irvine.oeis.a093.A093714;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A352931 a(n) = A093714(n) - n.
 * @author Gregory Morse
 */
public class A352931 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A352931() {
    super(1, new A093714(), (n, v) -> v.subtract(n));
  }
}
