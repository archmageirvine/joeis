package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.a005.A005153;
import irvine.oeis.a267.A267124;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378729 Characteristic function of the primitive practical numbers as a subsequence of the practical numbers.
 * @author Gregory Morse
 */
public class A378729 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A378729() {
    super(1, new A005153(), k -> A267124.isPrimitivePractical(k) ? Z.ONE : Z.ZERO);
  }
}
