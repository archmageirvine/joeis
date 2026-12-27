package irvine.oeis.a055;

import java.util.ArrayList;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A055327 Triangle of rooted identity trees with n nodes and k leaves.
 * @author Sean A. Irvine
 */
public class A055327 extends Sequence1 {

  private final ArrayList<Polynomial<Z>> mInput = new ArrayList<>();
  private final ArrayList<Polynomial<Z>> mRows = new ArrayList<>();
  {
    mInput.add(Polynomial.create(0, 1));
    mRows.add(Polynomial.create(1));
  }
  private int mN = 0;
  private int mM = 0;

  protected void step() {
    final Polynomial<Z> t = A055375.eulerRow(mInput, mRows, true);
    mInput.add(t);
    mRows.add(t);
  }

  @Override
  public Z next() {
    if (++mM > mInput.get(mN).degree()) {
      ++mN;
      mM = 1;
      step();
    }
    return mInput.get(mN).coeff(mM);
  }
}
