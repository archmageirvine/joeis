package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A359543 a(n) = 1 if A359542(n) = 0, otherwise a(n) = 0.
 * @author Gregory Morse
 */
public class A359543 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A359543() {
    super(1, new A359542(), n -> n.isZero() ? Z.ONE : Z.ZERO);
  }
}
