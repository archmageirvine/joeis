package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A262906 a(n) = n - A262904(n).
 * @author Gregory Morse
 */
public class A262906 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A262906() {
    super(0, new A262904(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
