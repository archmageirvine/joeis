package irvine.oeis.a055;

import java.util.ArrayList;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A055363 Triangle of asymmetric mobiles (circular rooted trees) with n nodes and k leaves.
 * @author Sean A. Irvine
 */
public class A055363 extends Sequence1 {

  private final ArrayList<Polynomial<Z>> mRows = new ArrayList<>();
  private final ArrayList<Polynomial<Z>> mLog = new ArrayList<>();
  private int mN = 1;
  private int mM = 0;

  {
    mRows.add(Polynomial.create(0, 1));
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      mLog.add(A055340.logRow(mRows, mLog));
      mRows.add(A055340.cycles(mLog, true));
      ++mN;
      mM = 1;
    }
    return mRows.get(mN - 1).coeff(mM);
  }
}
