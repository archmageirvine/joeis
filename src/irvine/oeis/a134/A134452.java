package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a065.A065363;

/**
 * A134452 Balanced ternary digital root of n.
 * @author Gregory Morse
 */
public class A134452 extends A065363 {

  /** Construct the sequence. */
  public A134452() {
    super();
  }

  @Override
  public Z next() {
    Z n = super.next();
    while (n.abs().compareTo(Z.ONE) > 0) {
      final int[] digits = ZUtils.digitCounts(BalancedTernaryCode.encode(n), 3);
      n = Z.valueOf(digits[1] - digits[2]);
    }
    return n;
  }
}
