package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378539 Characteristic function for numbers that have Zumkeller divisors.
 * @author Gregory Morse
 */
public class A378539 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A378539() {
    super(1, new A378446(), v -> (v.compareTo(Z.ZERO) > 0) ? Z.ONE : Z.ZERO);
  }
}
