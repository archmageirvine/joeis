package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A341286 Numbers k such that k plus the sum of the fifth powers of the digits of k is a cube.
 * @author Gregory Morse
 */
public class A341286 extends Sequence1 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      long s = 0;
      final String digits = mN.toString();
      for (int j = 0; j < digits.length(); ++j) {
        final int d = digits.charAt(j) - '0';
        s += d * d * d * d * d;
      }
      final Z value = mN.add(s);
      if (value.root(3).pow(3).equals(value)) {
        return mN;
      }
    }
  }
}
