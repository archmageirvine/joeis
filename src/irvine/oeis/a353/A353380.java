package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A353380 a(n) = 1 if A353354(n) [= Sum_{d|n} A332823(d)] is zero, otherwise 0.
 * @author Gregory Morse
 */
public class A353380 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A353380() {
    super(1, new A353354(), v -> v.isZero() ? Z.ONE : Z.ZERO);
  }
}
