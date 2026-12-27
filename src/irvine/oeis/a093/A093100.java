package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.DigitEdits;

/**
 * A093100 "Lucas-digits": start with "13", append sum of first 2 digits to the preceding number, drop first digit.
 * @author Gregory Morse
 */
public class A093100 extends Sequence1 {

  private String mN = "13";

  @Override
  public Z next() {
    final Z value = new Z(mN);
    final int sum = mN.charAt(0) + mN.charAt(1) - 2 * '0';
    mN = DigitEdits.number(mN.substring(1) + sum).toString();
    return value;
  }
}
