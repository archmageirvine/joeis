package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.DigitEdits;

/**
 * A330430 Consider integers k=0,1,2,... as strings. Compare each digit in the string, in left-to-right order, with the contents of a bag (multiset) of digits, which is initially empty. If digit d is in the bag delete d from both the string and the bag. What remains of any nonempty string is appended to the sequence and its digits are added to the bag.
 * @author Gregory Morse
 */
public class A330430 extends Sequence1 {

  private final int[] mBag = new int[10];
  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      final StringBuilder remaining = new StringBuilder();
      for (final char c : Long.toString(++mN).toCharArray()) {
        final int d = c - '0';
        if (mBag[d] > 0) {
          --mBag[d];
        } else {
          remaining.append(c);
        }
      }
      if (remaining.length() > 0) {
        for (int k = 0; k < remaining.length(); ++k) {
          ++mBag[remaining.charAt(k) - '0'];
        }
        return DigitEdits.number(remaining);
      }
    }
  }
}
