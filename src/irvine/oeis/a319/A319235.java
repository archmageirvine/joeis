package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A319235 The profile of the backtrack tree for the eight queens problem.
 * @author Georg Fischer, Gregory Morse
 */
public class A319235 extends FiniteSequence {

  private static void search(final long[] profile, final int level, final int available, final int left, final int right) {
    final int free = available & ~(left | right);
    profile[level] += Integer.bitCount(free);
    if (level < profile.length - 1) {
      for (int m = free; m != 0; m &= m - 1) {
        final int bit = m & -m;
        search(profile, level + 1, available ^ bit, (left | bit) << 1, (right | bit) >>> 1);
      }
    }
  }

  private final long[] mProfile;
  private int mColumn = 0;

  A319235(final int n) {
    super(0, FINITE, new Z[0]);
    mProfile = new long[n + 1];
    // Count the shallow levels first, then explore one first-row column per term.
    final long[] prefix = new long[n / 2 + 1];
    for (int i = 0; i < n / 2; ++i) {
      count(prefix, i);
    }
    super.add(Z.ONE);
    super.add(Z.valueOf(n));
    append(prefix);
  }

  private void count(final long[] profile, final int column) {
    final int bit = 1 << column;
    search(profile, 2, ((1 << (mProfile.length - 1)) - 1) ^ bit, bit << 1, bit >>> 1);
  }

  private void append(final long[] profile) {
    // Both boards have even side length. Reflect the first row about its midpoint.
    for (int k = super.size(); k < profile.length; ++k) {
      super.add(Z.valueOf(2 * profile[k]));
    }
  }

  private void advance() {
    final int half = mProfile.length / 2;
    if (mColumn < half) {
      count(mProfile, mColumn++);
      if (mColumn == half) {
        append(mProfile);
      }
    }
  }

  private void finish() {
    while (super.size() < mProfile.length) {
      advance();
    }
  }

  @Override
  public Z next() {
    advance();
    return super.next();
  }

  @Override
  public int size() {
    return Math.max(mProfile.length, super.size());
  }

  @Override
  public Z a(final long index) {
    if (index >= super.size()) {
      finish();
    }
    return super.a(index);
  }

  @Override
  public Z a(final Z index) {
    return a(index.intValueExact());
  }

  @Override
  public void add(final Z val) {
    finish();
    super.add(val);
  }

  @Override
  public Z[] getInitTerms() {
    finish();
    return super.getInitTerms();
  }

  @Override
  public String toString(final String separator) {
    finish();
    return super.toString(separator);
  }

  /** Construct the sequence. */
  public A319235() {
    this(8);
  }
}
