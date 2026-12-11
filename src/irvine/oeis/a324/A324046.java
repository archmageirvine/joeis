package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.a106.A106316;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A324046 a(n) = gcd(n, A106316(n)).
 * @author Gregory Morse
 */
public class A324046 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A324046() {
    super(1, (k, n) -> k.gcd(Z.valueOf(n)), new A106316());
  }
}
