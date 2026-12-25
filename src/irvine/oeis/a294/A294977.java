package irvine.oeis.a294;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A294977 Square array T(n, k) read by antidiagonals, n &gt; 0 and k &gt; 0: T(n, k) is the smallest positive integer that, when written in binary, contains both binary n and binary k as substrings.
 * @author Gregory Morse
 */
public class A294977 extends Sequence1 {

  /** Construct the sequence. */
  public A294977() {
    super();
  }

  private long mN = 0;
  private long mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    return BinarySubwords.smallestContainingBoth(Z.valueOf(mK), Z.valueOf(mN + 1 - mK));
  }
}
