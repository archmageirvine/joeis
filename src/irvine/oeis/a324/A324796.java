package irvine.oeis.a324;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a006.A006842;

/**
 * A324796 Irregular triangle read by rows: row n gives numerators of fractions in the Farey subsequence B(m).
 * @author Gregory Morse
 */
public class A324796 extends A006842 {
  private final boolean mDenominator;
  private long mOrder = 0;

  /** Construct the sequence. */
  public A324796() {
    this(false);
  }

  /**
   * Choose the reported part of each fraction.
   * @param denominator true for denominators rather than numerators
   */
  protected A324796(final boolean denominator) {
    mDenominator = denominator;
  }

  @Override
  protected void step() {
    super.step();
    super.step();
    ++mOrder;
    mTerms.removeIf(q -> q.num().compareTo(mOrder) > 0 || q.den().subtract(q.num()).compareTo(mOrder) > 0);
  }

  @Override
  protected Z select(final Q q) {
    return mDenominator ? q.den() : q.num();
  }
}
