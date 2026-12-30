package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A300191 Look and Say the digits of the last three terms, by increasing digit value. Start with a(1)=1, a(2)=2 and a(3)=3.
 * @author Gregory Morse
 */
public class A300191 extends Sequence1 {

  private String mA = "1";
  private String mB = "2";
  private String mC = "3";

  @Override
  public Z next() {
    final int[] counts = new int[10];
    for (final char c : (mA + mB + mC).toCharArray()) {
      ++counts[c - '0'];
    }
    final StringBuilder sb = new StringBuilder();
    for (int k = 0; k < counts.length; ++k) {
      if (counts[k] != 0) {
        sb.append(counts[k]).append(k);
      }
    }
    final Z res = new Z(mA);
    mA = mB;
    mB = mC;
    mC = sb.toString();
    return res;
  }
}
