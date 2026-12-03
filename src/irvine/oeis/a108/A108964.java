package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A108964 Write n in balanced ternary notation, omit any zeros and form the left-to-right alternating sum mod 3.
 * @author Gregory Morse
 */
public class A108964 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A108964() {
    super(0, new A001477(), A108964::alternatingSum);
  }

  private static Z alternatingSum(final Z n) {
    final String digits = BalancedTernaryCode.encode(n).toString(3);
    int sum = 0;
    int sign = 1;
    for (int k = 0; k < digits.length(); ++k) {
      final char digit = digits.charAt(k);
      if (digit != '0') {
        sum += digit == '1' ? sign : -sign;
        sign = -sign;
      }
    }
    return Z.valueOf(Math.floorMod(sum, 3));
  }
}
