package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A373886 a(n) is the least number whose binary expansion can be obtained by reversing one or more consecutive bits in the binary expansion of n.
 * @author Gregory Morse
 */
public class A373886 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    final String bits = mN.toString(2);
    Z least = mN;
    for (int j = 0; j < bits.length(); ++j) {
      for (int k = j + 2; k <= bits.length(); ++k) {
        final String s = bits.substring(0, j) + new StringBuilder(bits.substring(j, k)).reverse() + bits.substring(k);
        least = least.min(new Z(s, 2));
      }
    }
    return least;
  }
}
