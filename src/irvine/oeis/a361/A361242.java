package irvine.oeis.a361;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a003.A003168;

/**
 * A361242 Number of nonequivalent noncrossing cacti with n nodes up to rotation.
 * @author Gregory Morse
 */
public class A361242 extends Sequence0 {

  private final A003168 mBlobs = new A003168();
  protected final List<Z> mF = new ArrayList<>();
  private final List<Z> mSquare = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      mSquare.add(Z.ZERO);
      mLog.add(Z.ZERO);
      return Z.ONE;
    }
    final Z f = mBlobs.next();
    mF.add(f);
    // D = x F^2; compute x D'/(1-D) for the nontrivial rotations.
    Z square = Z.ZERO;
    for (int j = 0; j < mN; ++j) {
      square = square.add(mF.get(j).multiply(mF.get(mN - 1 - j)));
    }
    mSquare.add(square);
    Z log = square.multiply(mN);
    Z sum = f;
    for (int j = 1; j < mN; ++j) {
      log = log.add(mSquare.get(j).multiply(mLog.get(mN - j)));
      if (mN % j == 0) {
        sum = sum.add(mLog.get(j).multiply(Functions.PHI.z(mN / j)));
      }
    }
    mLog.add(log);
    return sum.divide(mN);
  }
}
