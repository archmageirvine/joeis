package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.EulerTransform;

/**
 * A403523 Number of connected unlabeled block graphs on 2n vertices in which every vertex has odd degree.
 * @author Gregory Morse
 */
public class A403523 extends Sequence1 {

  private final List<Z> mU = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mV = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mB = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mC = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mG = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mH = new ArrayList<>(List.of(Z.ONE));
  private final EulerTransform mF = new EulerTransform(new LambdaSequence(1, k -> mU.get(k.intValue())));
  private final EulerTransform mEven = new EulerTransform(new LambdaSequence(1, k -> mV.get(k.intValue())));
  private final EulerTransform mP = new EulerTransform(new LambdaSequence(1,
    k -> (k & 1) == 0 ? mB.get(k.intValue() / 2) : mC.get(k.intValue())));
  private Z mPrevious = Z.ONE;
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    // At odd degree U alone advances. The odd coefficient of P gives the next V.
    mU.add(mPrevious);
    mC.add(mF.next());
    mV.add(mP.next());
    mU.add(Z.ZERO);
    mC.add(Z.ZERO);
    final Z f = mF.next();
    final Z g = mEven.next();
    mG.add(g);
    // H(x)G(x)=G(x^2); store even-degree coefficients of all three series.
    Z h = (mN & 1) == 0 ? mG.get(mN / 2) : Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      h = h.subtract(mG.get(k).multiply(mH.get(mN - k)));
    }
    mH.add(h);
    mB.add(g.add(h).divide2());
    mPrevious = mP.next();
    Z count = f.add(g.subtract(h).divide2());
    for (int k = 1; k <= mN; ++k) {
      count = count.subtract(mU.get(2 * k - 1).multiply(mC.get(2 * (mN - k) + 1)));
      count = count.subtract(mV.get(k).multiply(mB.get(mN - k)));
    }
    return count;
  }
}
