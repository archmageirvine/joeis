package irvine.oeis.a305;

import irvine.oeis.a046.A046523;
import irvine.oeis.a278.A278233;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305789 Filter-sequence combining prime signature of n (A046523) and similar signature for GF(2)[X]-factorization (A278233).
 * @author Gregory Morse
 */
public class A305789 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305789() {
    super(1, new A046523(), new A278233());
  }
}
