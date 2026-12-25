package irvine.oeis.a197;

import irvine.oeis.base.DecimalSumCounts;

/**
 * A197357 Number of n-digits integers for which the sum of the odd-positioned digits equals the sum of the even-positioned digits.
 * @author Gregory Morse
 */
public class A197357 extends DecimalSumCounts {

  /** Construct the sequence. */
  public A197357() {
    super(1, Type.ALTERNATING);
  }
}
