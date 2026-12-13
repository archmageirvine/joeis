package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.a004.A004016;
import irvine.oeis.memory.MemorySequence;

/**
 * Theta series of the overlattices of A5.
 * @author Gregory Morse
 */
public class A5GlueThetaSeries extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final MemorySequence mA2 = MemorySequence.cachedSequence(new A004016());
  private final int mIndex;
  private final int mScale;
  private final long mDenominator;
  private List<Polynomial<Z>> mProducts;
  private int mDegree = -1;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param index index of A5 in the overlattice (a divisor of 6)
   * @param scale exponent multiplier for the half squared norm
   */
  protected A5GlueThetaSeries(final int index, final int scale) {
    mIndex = index;
    mScale = scale;
    mDenominator = 3L * index * index;
  }

  @Override
  public Z next() {
    final int degree = ++mN / mScale;
    if (degree > mDegree) {
      mDegree = Math.max(16, 2 * degree);
      final List<Z> root = new ArrayList<>();
      final List<Z> other = new ArrayList<>();
      for (int j = 0; j <= mDegree; ++j) {
        root.add(mA2.a(j));
        // The two nonzero cosets share the terms of A2* with fractional exponent 1/3.
        other.add(mA2.a(3L * j + 1).divide2());
      }
      final Polynomial<Z> a = RING.create(root);
      final Polynomial<Z> b = RING.create(other);
      mProducts = List.of(RING.multiply(a, a, mDegree), RING.multiply(a, b, mDegree), RING.multiply(b, b, mDegree));
    }

    // Split the six coordinates into triples. In glue class r the first triple
    // has sum h/index with h = 3r (mod index), and the second has the opposite sum.
    final long bound = Functions.SQRT.l(mDenominator * mN / mScale);
    Z sum = Z.ZERO;
    for (int r = 0; r < mIndex; ++r) {
      for (long h = -bound + Math.floorMod(3L * r + bound, mIndex); h <= bound; h += mIndex) {
        final long u = (h - 3L * r) / mIndex;
        final long v = -u - 6L * r / mIndex;
        final int cosets = (u % 3 == 0 ? 0 : 1) + (v % 3 == 0 ? 0 : 1);
        final long numerator = mScale * (h * h + (long) mIndex * mIndex * cosets);
        final long rest = mN * mDenominator - numerator;
        if (rest >= 0 && rest % (mDenominator * mScale) == 0) {
          sum = sum.add(mProducts.get(cosets).coeff((int) (rest / (mDenominator * mScale))));
        }
      }
    }
    return sum;
  }
}
