package irvine.oeis.a097;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A097592 Triangle read by rows: T(n,k) is the number of permutations of [n] with exactly k increasing runs of even length.
 * @author Gregory Morse
 */
public class A097592 extends BaseTriangle {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mInverse = new ArrayList<>();
  private final List<Polynomial<Z>> mCounts = new ArrayList<>();
  private final IntPredicate mMarked;

  protected A097592(final IntPredicate marked, final int min) {
    super(0, 0, 0, n -> n / min + 1);
    mMarked = marked;
    mInverse.add(RING.one());
    mCounts.add(RING.one());
  }

  /** Construct the sequence. */
  public A097592() {
    this(k -> (k & 1) == 0, 2);
  }

  // Run theorem: mark the selected lengths, invert as an OGF and then as an EGF.
  private void advance() {
    final int n = mCounts.size();
    Polynomial<Z> inv = RING.zero();
    for (int i = 1; i <= n; ++i) {
      inv = RING.subtract(inv, RING.shift(mInverse.get(n - i), mMarked.test(i) ? 1 : 0));
    }
    mInverse.add(inv);
    Polynomial<Z> row = RING.zero();
    Z bin = Z.ONE;
    for (int i = 1; i <= n; ++i) {
      bin = bin.multiply(n - i + 1).divide(i);
      row = RING.subtract(row, RING.multiply(RING.multiply(mInverse.get(i), mCounts.get(n - i)), bin));
    }
    mCounts.add(row);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    while (mCounts.size() <= n) {
      advance();
    }
    return mCounts.get(n).coeff(k);
  }
}
