package irvine.oeis.a293;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A293232 Restricted growth sequence transform of A293231, where A293231(n) = Product_{d|n, d&lt;n} A019565(A193231(d)).
 * @author Gregory Morse
 */
public class A293232 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A293232() {
    super(1, new A293231());
  }
}
