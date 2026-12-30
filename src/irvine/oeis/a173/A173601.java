package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A173601 Greatest inverse of A071542, i.e., a(n) = maximal i such that A071542(i) = n.
 * @author Gregory Morse
 */
public class A173601 extends Sequence0 {

  private long mEnd = -1;

  @Override
  public Z next() {
    // The parent map is nondecreasing. The next level ends at the
    // last vertex whose parent belongs to the current or an earlier level.
    final long end = mEnd;
    do {
      ++mEnd;
    } while (mEnd + 1 - Long.bitCount(mEnd + 1) <= end);
    return Z.valueOf(mEnd);
  }
}
