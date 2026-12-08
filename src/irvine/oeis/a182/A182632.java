package irvine.oeis.a182;

import irvine.oeis.a161.A161644;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A182632 Toothpick sequence on the hexagonal net starting from a node.
 * @author Gregory Morse
 */
public class A182632 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A182632() {
    super(0, new A161644(), v -> v.isZero() ? v : v.multiply2().add(1));
  }
}
