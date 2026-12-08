package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.a394.A394166;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A396192 A394166(n) written in binary.
 * @author Gregory Morse
 */
public class A396192 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A396192() {
    super(new A394166(), v -> new Z(v.toString(2)));
  }
}
