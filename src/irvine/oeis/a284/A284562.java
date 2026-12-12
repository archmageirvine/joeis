package irvine.oeis.a284;

import irvine.math.z.ExactQuotient;
import irvine.oeis.a227.A227349;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A284562 Product / LCM of the lengths of 1-runs in binary representation of n: a(n) = A227349(n) / A284569(n).
 * @author Gregory Morse
 */
public class A284562 extends PairTransformSequence {

  /** Construct the sequence. */
  public A284562() {
    super(0, new A227349(), new A284569(), (n, u, v) -> ExactQuotient.divide(u, v));
  }
}
