package irvine.oeis.a272;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.oeis.SegmentedArithmeticEquality;

/**
 * A272553 Numbers n whose sum of divisors equals the sum of divisors of 2n+1.
 * @author Gregory Morse
 */
public class A272553 extends SegmentedArithmeticEquality {

  /** Construct the sequence. */
  public A272553() {
    super(1, 0, 2, 1, SegmentedMultiplicativeSieve::sigma);
  }
}
