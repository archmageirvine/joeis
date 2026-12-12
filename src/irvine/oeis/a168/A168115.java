package irvine.oeis.a168;

import irvine.math.z.ExactQuotient;
import irvine.oeis.a139.A139560;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A168115 a(n) = A139560(n+1)/2.
 * @author Gregory Morse
 */
public class A168115 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A168115() {
    super(1, new A139560().skip(), k -> ExactQuotient.divide(k, 2));
  }
}
