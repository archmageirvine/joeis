package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.a101.A101337;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A306354 a(n) = gcd(n, A101337(n)).
 * @author Gregory Morse
 */
public class A306354 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A306354() {
    super(1, new A101337(), (n, v) -> v.gcd(Z.valueOf(n)));
  }
}
