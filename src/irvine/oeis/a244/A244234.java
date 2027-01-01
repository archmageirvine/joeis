package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A244234 a(n) = n - A244232(n).
 * @author Gregory Morse
 */
public class A244234 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A244234() {
    super(0, new A244232(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
