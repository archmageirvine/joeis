package irvine.oeis.a267;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A267760 a(n+1) contains as substring the sum of its first digit plus the last digit of a(n); lexicographic first permutation of the nonnegative integers with this property.
 * @author Gregory Morse
 */
public class A267760 extends Sequence0 {

  private final BitSet mUsed = new BitSet();
  private final int[] mStart = new int[10];
  private int mDigit = 0;

  @Override
  public Z next() {
    // Candidates rejected for a particular last digit remain ineligible for it.
    int k = mUsed.nextClearBit(mStart[mDigit]);
    while (true) {
      final String s = Integer.toString(k);
      if (s.contains(Integer.toString(mDigit + s.charAt(0) - '0'))) {
        mUsed.set(k);
        mStart[mDigit] = k;
        mDigit = k % 10;
        return Z.valueOf(k);
      }
      k = mUsed.nextClearBit(k + 1);
    }
  }
}
