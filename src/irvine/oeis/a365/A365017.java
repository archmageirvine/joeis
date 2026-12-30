package irvine.oeis.a365;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A365017 a(n) is the least nonnegative integer not already in the sequence whose binary expansion is not the concatenation of any two earlier terms.
 * @author Gregory Morse
 */
public class A365017 extends Sequence1 {

  private final BitSet mSeen = new BitSet();
  private int mN;

  protected A365017(final int start) {
    mN = start;
  }

  /** Construct the sequence. */
  public A365017() {
    this(0);
  }

  private boolean forbidden(final int n) {
    for (int k = 1; (n >>> k) != 0; ++k) {
      final int left = n >>> k;
      final int right = n - (left << k);
      // A suffix cannot have leading zeros, except for 0 itself.
      if ((k == 1 || right >= (1 << (k - 1))) && left != right && mSeen.get(left) && mSeen.get(right)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    while (forbidden(mN)) {
      ++mN;
    }
    mSeen.set(mN);
    return Z.valueOf(mN++);
  }
}
