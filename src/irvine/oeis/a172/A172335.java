package irvine.oeis.a172;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.oeis.SegmentedArithmeticEquality;

/**
 * A172335 Numbers k such that k and k+17 have same sum of divisors.
 * @author Gregory Morse
 */
public class A172335 extends SegmentedArithmeticEquality {

  /** Construct the sequence. */
  public A172335() {
    super(1, 0, 1, 17, SegmentedMultiplicativeSieve::sigma);
  }
}
