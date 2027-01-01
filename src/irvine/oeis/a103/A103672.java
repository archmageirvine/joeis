package irvine.oeis.a103;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000142;

/**
 * A103672 Greatest m &lt; n such that the binary representation of n! contains m!.
 * @author Gregory Morse
 */
public class A103672 extends Sequence1 {

  private final Sequence mFactorials = new A000142().skip(1);
  private final List<Integer> mLow = new ArrayList<>();
  {
    mLow.add(1);
  }

  @Override
  public Z next() {
    final Z f = mFactorials.next();
    final int low = f.shiftRight(f.getLowestSetBit()).intValue();
    final int n = mLow.size();
    mLow.add(low);
    final String s = f.toString(2);
    int run = 0;
    int max = 0;
    for (int j = 0; j < s.length(); ++j) {
      if (s.charAt(j) == '0') {
        ++run;
      } else {
        max = Math.max(max, run);
        run = 0;
      }
    }
    for (int k = n - 1; k > 0; --k) {
      // If the trailing zeros of k! fit only at the end of n!, the odd
      // parts must agree in their low bits. The odd part of 18! exceeds 2^32.
      if (k >= 18 && k - Integer.bitCount(k) > max && mLow.get(k) != low) {
        continue;
      }
      if (s.contains(Functions.FACTORIAL.z(k).toString(2))) {
        return Z.valueOf(k);
      }
    }
    return Z.ZERO;
  }
}
