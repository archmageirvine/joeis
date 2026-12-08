package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a252.A252463;

/**
 * A364296 Odd numbers k for which A292943(k) == A292944(k).
 * @author Gregory Morse
 */
public class A364296 extends Sequence1 {

  private final A252463 mParent = new A252463();
  private long mN = -1;

  static long mirroredMask(final long n) {
    final long leading = Long.highestOneBit(n);
    final long next = leading >>> 1;
    // Outside the leading bit, each 01 transition marks a 3-mod-6
    // label on the mirrored trajectory; a leading 11 marks one too.
    return (n & ~(n >>> 1) & ~leading) | (n & next);
  }

  private boolean matches(final long n) {
    long mask = mirroredMask(n);
    if (mask == 0) {
      return n == 1;
    }
    final boolean multipleOfThree = n % 3 == 0;
    if (multipleOfThree != ((mask & 1) != 0)) {
      return false;
    }
    // At an odd label the prime shift changes factors 3 and 5 to 2 and 3.
    // If the result is even, the next step removes one factor of 2 instead.
    final boolean multipleOfFive = n % 5 == 0;
    if ((!multipleOfThree && multipleOfFive) != ((mask & 2) != 0)
      || (multipleOfThree ? n % 9 != 0 && multipleOfFive : !multipleOfFive && n % 7 == 0) != ((mask & 4) != 0)) {
      return false;
    }
    Z label = Z.valueOf(n);
    while (mask != 0 && !label.isOne()) {
      if ((label.mod(6) == 3) != ((mask & 1) != 0)) {
        return false;
      }
      label = mParent.a(label);
      mask >>>= 1;
    }
    // A label other than a power of 2 must pass through an odd multiple
    // of 3 before reaching the root: the last odd prime to disappear is 3.
    return mask == 0 && label.bitCount() == 1;
  }

  @Override
  public Z next() {
    do {
      mN += 2;
    } while (!matches(mN));
    return Z.valueOf(mN);
  }
}
