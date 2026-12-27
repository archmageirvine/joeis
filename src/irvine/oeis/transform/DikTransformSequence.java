package irvine.oeis.transform;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A sequence comprising the bracelet, indistinct, unlabeled transform.
 * @author Sean A. Irvine
 */
public class DikTransformSequence extends AbstractSequence {

  private static final int DEFOFF = 1;
  private final Sequence mSeq;
  private final CycleTransformSequence mCycle;
  private final ArrayList<Z> mA = new ArrayList<>();
  private final ArrayList<Z> mReflection = new ArrayList<>();
  private int mN = -1;

  private static final class MySequence extends Sequence0 {

    private final ArrayList<Z> mA;
    private MySequence(final ArrayList<Z> a) {
      mA = a;
    }
    @Override
    public Z next() {
      return mA.get(mA.size() - 1);
    }
  }

  /**
   * Creates a new bracelet, indistinct, unlabeled transform.
   * @param offset first index of target sequence
   * @param seq underlying sequence
   * @param skip number of terms to skip
   */
  public DikTransformSequence(final int offset, final Sequence seq, final int skip) {
    super(offset);
    mSeq = seq;
    for (int k = 0; k < skip; ++k) {
      seq.next();
    }
    mCycle = new CycleTransformSequence(offset, new MySequence(mA), 0);
  }

  /**
   * Creates a new bracelet, indistinct, unlabeled transform.
   * @param seq underlying sequence
   * @param skip number of terms to skip
   */
  public DikTransformSequence(final Sequence seq, final int skip) {
    this(DEFOFF, seq, skip);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      mA.add(Z.ZERO);
      mReflection.add(Z.ZERO);
      mCycle.next();
      return Z.ONE;
    }
    final Z y = mSeq.next();
    if (y == null) {
      return null;
    }
    mA.add(y);
    // Reflections: (2*A(x) + A(x)^2 + A(x^2))/(1-A(x^2)).
    Z b = y.multiply2();
    if ((mN & 1) == 0) {
      b = b.add(mA.get(mN / 2));
    }
    for (int k = 1; k < mN; ++k) {
      b = b.add(mA.get(k).multiply(mA.get(mN - k)));
    }
    for (int k = 1; 2 * k < mN; ++k) {
      b = b.add(mA.get(k).multiply(mReflection.get(mN - 2 * k)));
    }
    mReflection.add(b);
    return b.divide2().add(mCycle.next()).divide2();
  }
}
