package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.a343.A343654;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A225520 The number of subsets of the set of divisors of n in which elements are pairwise coprime.
 * @author Gregory Morse
 */
public class A225520 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A225520() {
    super(1, new A343654(), Z::multiply2);
  }
}
