package irvine.oeis.a360;

import irvine.oeis.base.DigitLengthOrder;

/**
 * A360982 Order the nonnegative integers by increasing binary length of values, then by decreasing binary length of values squared, then by increasing binary length of values cubed, etc.
 * @author Gregory Morse
 */
public class A360982 extends DigitLengthOrder {

  /** Construct the sequence. */
  public A360982() {
    super(2, (x, y) -> {
      final int cmp = x.compareTo(y);
      if (cmp == 0) {
        return 0;
      }
      return (A360963.firstDifference(Math.max(x, y), Math.min(x, y)) & 1) == 1 ? cmp : -cmp;
    });
  }
}
