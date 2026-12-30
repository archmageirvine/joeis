package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A143220 a(0)=1. For n &gt;=1, a(n) = 1 if the binary representation of n occurs at least once in the concatenation of (a(0),a(1),...,a(n-1)). a(n) = 0 otherwise.
 * @author Gregory Morse
 */
public class A143220 extends Sequence0 {

  private final StringBuilder mDigits = new StringBuilder();
  private final int mInitial;
  private final boolean mMatch;

  protected A143220(final int initial, final boolean match) {
    mInitial = initial;
    mMatch = match;
  }

  /** Construct the sequence. */
  public A143220() {
    this(1, true);
  }

  @Override
  public Z next() {
    final int n = mDigits.length();
    final int bit = n == 0 ? mInitial : (mDigits.indexOf(Integer.toBinaryString(n)) >= 0) == mMatch ? 1 : 0;
    mDigits.append(bit);
    return Z.valueOf(bit);
  }
}
