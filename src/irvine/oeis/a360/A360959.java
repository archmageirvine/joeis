package irvine.oeis.a360;

import irvine.oeis.base.DigitLengthOrder;

/**
 * A360959 Order the nonnegative integers by increasing number of digits in base 2, then by decreasing number of digits in base 3, then by increasing number of digits in base 4, etc.
 * @author Gregory Morse
 */
public class A360959 extends DigitLengthOrder {

  /** Construct the sequence. */
  public A360959() {
    super(2, (x, y) -> {
      final int cmp = x.compareTo(y);
      if (cmp == 0) {
        return 0;
      }
      return (A360964.firstDifference(Math.max(x, y), Math.min(x, y)) & 1) == 0 ? cmp : -cmp;
    });
  }
}
