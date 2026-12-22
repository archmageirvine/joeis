package irvine.oeis.a223;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.oeis.SegmentedArithmeticEquality;

/**
 * A223091 Numbers k such that sigma(k - 2) = sigma(k + 2).
 * @author Gregory Morse
 */
public class A223091 extends SegmentedArithmeticEquality {

  /** Construct the sequence. */
  public A223091() {
    super(3, -2, 1, 2, SegmentedMultiplicativeSieve::sigma);
  }
}
