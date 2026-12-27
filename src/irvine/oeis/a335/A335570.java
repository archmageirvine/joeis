package irvine.oeis.a335;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.DiagonalIncrementWalks;

/**
 * A335570 Number A(n,k) of n-step k-dimensional nonnegative lattice walks starting at the origin and using steps that increment all components or decrement one component by 1; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A335570 extends Sequence0 {
  private final List<DiagonalIncrementWalks> mColumns = new ArrayList<>();
  private int mDimension = -1;

  @Override
  public Z next() {
    if (mDimension < 0) {
      mDimension = mColumns.size();
      mColumns.add(new DiagonalIncrementWalks(mDimension + 1));
    }
    // At dimension zero the diagonal increment is the sole step.
    return mDimension == 0 ? zeroDimension() : mColumns.get(--mDimension).next();
  }

  private Z zeroDimension() {
    --mDimension;
    return Z.ONE;
  }
}
