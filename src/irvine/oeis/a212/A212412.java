package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.a181.A181935;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A212412 Parity of curling number of binary expansion of n.
 * @author Gregory Morse
 */
public class A212412 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A212412() {
    super(0, new A181935(), n -> n.and(Z.ONE));
  }
}
