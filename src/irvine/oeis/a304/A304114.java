package irvine.oeis.a304;

import irvine.oeis.a098.A098550;
import irvine.oeis.a246.A246277;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A304114 Restricted growth sequence transform of A246277(A098550(n)), related to indices in the prime factorization of Yellowstone permutation.
 * @author Gregory Morse
 */
public class A304114 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304114() {
    super(1, new DirectTransformSequence(1, new A246277(), new A098550()));
  }
}
