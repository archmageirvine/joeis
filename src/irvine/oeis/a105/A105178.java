package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.DistinctSequence;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001113;

/**
 * A105178 Digits in order in which they appear in decimal expansion of e.
 * @author Georg Fischer
 */
public class A105178 extends FiniteSequence {

  /** Construct the sequence. */
  public A105178() {
    super(1, FINITE, new Z[0]);
    final DistinctSequence digits = new DistinctSequence(new A001113());
    for (int k = 0; k < 10; ++k) {
      add(digits.next());
    }
  }
}
