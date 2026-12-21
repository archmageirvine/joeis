package irvine.oeis.a304;

import irvine.oeis.a046.A046523;
import irvine.oeis.a098.A098550;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A304115 Restricted growth sequence transform of A046523(A098550(n)), a filter sequence based on the prime signature of the Yellowstone permutation.
 * @author Gregory Morse
 */
public class A304115 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304115() {
    super(1, new DirectTransformSequence(1, new A046523(), new A098550()));
  }
}
