package irvine.oeis.a060;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A060730 a(n) = a(n-1) + a(n - 1 minus the number of terms of a(k) == n (mod 3) so far).
 * @author Sean A. Irvine
 */
public class A060730 extends CachedSequence {

  private final int[] mCounts;

  protected A060730(final int mod) {
    super(1);
    mCounts = new int[mod];
  }

  /** Construct the sequence. */
  public A060730() {
    this(3);
  }

  protected int residue(final int n) {
    return n % mCounts.length;
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    // The residue counts require the entire preceding prefix, even for direct access.
    while (values().size() < n - 1) {
      a(values().size() + 1);
    }
    final Z t = n <= mCounts.length ? index : a(n - 1).add(a(n - 1 - mCounts[residue(n)]));
    ++mCounts[(int) t.mod(mCounts.length)];
    return t;
  }
}
