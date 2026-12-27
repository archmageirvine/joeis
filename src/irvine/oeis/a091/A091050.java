package irvine.oeis.a091;

import java.util.BitSet;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001597;

/**
 * A091050 Number of divisors of n that are perfect powers.
 * @author Gregory Morse
 */
public class A091050 extends Sequence1 {

  private final Sequence mIndicator;
  private final boolean mProper;
  private final BitSet mMembers = new BitSet();
  private int mN;

  protected A091050(final Sequence members, final boolean include, final boolean proper) {
    mIndicator = new CharacteristicFunction(1, members, include, 7);
    mProper = proper;
  }

  /** Construct the sequence. */
  public A091050() {
    this(new A001597(), true, false);
  }

  @Override
  public Z next() {
    mMembers.set(++mN, !mIndicator.next().isZero());
    return Integers.SINGLETON.countdiv(mN, d -> (!mProper || d != mN) && mMembers.get(d));
  }
}
