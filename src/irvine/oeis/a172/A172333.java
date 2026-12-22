package irvine.oeis.a172;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.oeis.SegmentedArithmeticEquality;

/**
 * A172333 Numbers m such that m and m+22 have the same sum of divisors.
 * @author Gregory Morse
 */
public class A172333 extends SegmentedArithmeticEquality {

  /** Construct the sequence. */
  public A172333() {
    super(1, 0, 1, 22, SegmentedMultiplicativeSieve::sigma);
  }
}
