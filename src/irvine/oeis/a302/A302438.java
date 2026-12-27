package irvine.oeis.a302;

import irvine.oeis.base.DigitMultisetSelector;

/**
 * A302438 Numbers with digits in nondecreasing order and even digital sum (in base 10) whose digits can be partitioned in two multisets with equal digital sum.
 * @author Gregory Morse
 */
public class A302438 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A302438() {
    super(1, false, false, "123456789", (digits, sum, product) -> (sum & 1) == 0 && DigitMultisetSelector.halfSubset(digits, sum));
  }
}
