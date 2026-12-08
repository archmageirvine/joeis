package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.a394.A394166;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A396191 Length of binary representation of A394166(n).
 * @author Gregory Morse
 */
public class A396191 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A396191() {
    super(new A394166(), v -> Z.valueOf(Math.max(1, v.bitLength())));
  }
}
