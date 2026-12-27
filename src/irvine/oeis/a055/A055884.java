package irvine.oeis.a055;

import java.util.ArrayList;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.Sequence;
import irvine.oeis.a008.A008284;

/**
 * A055884 Euler transform of partition triangle A008284.
 * @author Sean A. Irvine
 */
public class A055884 extends Sequence1 {

  private final ArrayList<Polynomial<Z>> mInput = new ArrayList<>();
  private final ArrayList<Polynomial<Z>> mRows = new ArrayList<>();
  private Sequence mSource;
  private int mN = 0;
  private int mM = 0;

  protected Sequence getUnderlyingSequence() {
    return new A008284();
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      if (mN == 0) {
        mSource = getUnderlyingSequence();
        mRows.add(Polynomial.create(1));
      }
      mInput.add(A055375.readRow(mSource, ++mN, 1));
      mRows.add(A055375.eulerRow(mInput, mRows, false));
      mM = 1;
    }
    return mRows.get(mN).coeff(mM);
  }
}
