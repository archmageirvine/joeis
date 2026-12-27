package irvine.oeis.a055;

import java.util.ArrayList;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.Sequence;
import irvine.oeis.a008.A008284;

/**
 * A055889 CIK transform of partition triangle A008284.
 * @author Sean A. Irvine
 */
public class A055889 extends Sequence1 {

  private final ArrayList<Polynomial<Z>> mRows = new ArrayList<>();
  private final ArrayList<Polynomial<Z>> mLog = new ArrayList<>();
  private final Sequence mSeq;
  private Polynomial<Z> mCurrent;
  private int mN = -1;
  private int mM = 0;

  protected A055889(final Sequence under) {
    mSeq = under;
  }

  /** Construct the sequence. */
  public A055889() {
    this(new A008284());
    next();
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      mRows.add(A055375.readRow(mSeq, ++mN + 1, 1));
      if (mN == 0) {
        mCurrent = Polynomial.create(0);
      } else {
        mLog.add(A055340.logRow(mRows, mLog));
        mCurrent = A055340.cycles(mLog, false);
      }
      mM = 1;
    }
    return mCurrent.coeff(mM);
  }
}
