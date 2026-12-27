package irvine.oeis.a124;

import java.util.ArrayList;
import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A124380 O.g.f.: A(x) = Sum_{n&gt;=0} x^n*Product_{k=0..n} (1 + k*x).
 * @author Gregory Morse
 */
public class A124380 extends Sequence0 {

  private final IntFunction<Z> mFactor;
  private final int mPower;
  private final ArrayList<Z> mProduct = new ArrayList<>();
  private final ArrayList<Z> mSums = new ArrayList<>();
  private int mN = -1;

  protected A124380(final IntFunction<Z> factor, final int power) {
    mFactor = factor;
    mPower = power;
    mProduct.add(Z.ONE);
  }

  /** Construct the sequence. */
  public A124380() {
    this(Z::valueOf, 1);
  }

  @Override
  public Z next() {
    final Z f = mFactor.apply(++mN);
    for (int j = 0; j < mPower; ++j) {
      mProduct.add(Z.ZERO);
      for (int k = mProduct.size() - 1; k > 0; --k) {
        mProduct.set(k, mProduct.get(k).add(f.multiply(mProduct.get(k - 1))));
      }
    }
    while (mSums.size() < mN + mProduct.size()) {
      mSums.add(Z.ZERO);
    }
    for (int k = 0; k < mProduct.size(); ++k) {
      mSums.set(mN + k, mSums.get(mN + k).add(mProduct.get(k)));
    }
    return mSums.get(mN);
  }
}
