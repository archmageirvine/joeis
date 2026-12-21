package irvine.oeis.a305;

import irvine.oeis.a278.A278233;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305788 Restricted growth sequence transform of A278233, filter-sequence for GF(2)[X]-factorization.
 * @author Gregory Morse
 */
public class A305788 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305788() {
    super(1, new A278233());
  }
}
