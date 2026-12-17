package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.DistinctSequence;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a000.A000796;

/**
 * A171091 Digits in the order in which they appear in the fractional part of the decimal expansion of Pi.
 * @author Georg Fischer
 */
public class A171091 extends FiniteSequence {

  /** Construct the sequence. */
  public A171091() {
    super(1, FINITE, new Z[0]);
    final DistinctSequence digits = new DistinctSequence(new A000796().skip());
    for (int k = 0; k < 10; ++k) {
      add(digits.next());
    }
  }
}
