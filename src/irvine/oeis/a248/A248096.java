package irvine.oeis.a248;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A248096 Number of ordered trees with n edges such that non-leaf vertices at even (odd) level have an odd (even) number of children.
 * @author Gregory Morse
 */
public class A248096 extends Sequence0 {

  private final boolean mOdd;
  private final List<Z> mG = new ArrayList<>();
  private final List<Z> mH = new ArrayList<>();
  private final List<Z> mGG = new ArrayList<>();
  private final List<Z> mHH = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param odd require odd positive degree at even levels
   */
  protected A248096(final boolean odd) {
    mOdd = odd;
  }

  /** Construct the sequence. */
  public A248096() {
    this(true);
  }

  private Z square(final List<Z> terms, final int n) {
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.add(terms.get(k).multiply(terms.get(n - k)));
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mG.size();
    // G-1 = xH + x^2 H^2 (G-1), H = 1 + x^2 G^2 H.
    Z g = n == 0 ? Z.ONE : mH.get(n - 1);
    Z h = n == 0 ? Z.ONE : Z.ZERO;
    for (int j = 0; j <= n - 2; ++j) {
      h = h.add(mGG.get(n - 2 - j).multiply(mH.get(j)));
      if (j > 0) {
        g = g.add(mHH.get(n - 2 - j).multiply(mG.get(j)));
      }
    }
    mG.add(g);
    mH.add(h);
    mGG.add(square(mG, n));
    mHH.add(square(mH, n));
    return mOdd ? g : h;
  }
}
