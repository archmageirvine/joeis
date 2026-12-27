package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.a353.A353459;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A359469 a(n) = A353459(n) mod 2.
 * @author Gregory Morse
 */
public class A359469 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A359469() {
    super(1, new A353459(), v -> v.isOdd() ? Z.ONE : Z.ZERO);
  }
}
