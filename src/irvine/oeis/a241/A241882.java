package irvine.oeis.a241;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/**
 * A241882 Numbers with d digits that are divisible by 2^d and have at most 2 distinct digits: exactly one even digit and at most one odd digit.
 * @author Gregory Morse
 */
public class A241882 extends Sequence1 {

  private final Z[] mSuffix = new Z[25];
  private Z mPlace = Z.ONE;
  private int mDigits = 0;
  private Iterator<Z> mTerms = List.<Z>of().iterator();

  /** Construct the sequence. */
  public A241882() {
    Arrays.fill(mSuffix, Z.ZERO);
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final TreeSet<Z> row = new TreeSet<>();
      for (int j = 0; j < mSuffix.length; ++j) {
        // Since 10^d / 2^d is odd, the next digit has a uniquely determined parity.
        final int digit = mSuffix[j].testBit(mDigits) ? 2 * (j % 5) + 1 : 2 * (j / 5);
        mSuffix[j] = mSuffix[j].add(mPlace.multiply(digit));
        if (digit != 0) {
          row.add(mSuffix[j]);
        }
      }
      ++mDigits;
      mPlace = mPlace.multiply(10);
      mTerms = row.iterator();
    }
    return mTerms.next();
  }
}
