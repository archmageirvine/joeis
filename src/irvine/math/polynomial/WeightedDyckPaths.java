package irvine.math.polynomial;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.group.PolynomialRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Polynomial moments of a Stieltjes continued fraction with monomial numerators.
 * @author Gregory Morse
 */
public class WeightedDyckPaths {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mPaths = new ArrayList<>();
  private final IntToLongFunction mWeight;
  private final IntUnaryOperator mDegree;

  /**
   * Count Dyck paths by semilength, weighting each down-step from height h
   * by weight(h) times x raised to degree(h).
   * @param weight scalar factor
   * @param degree power of x
   */
  public WeightedDyckPaths(final IntToLongFunction weight, final IntUnaryOperator degree) {
    mWeight = weight;
    mDegree = degree;
    mPaths.add(RING.one());
  }

  private void step() {
    mPaths.add(RING.zero());
    Polynomial<Z> down = RING.zero();
    for (int h = mPaths.size() - 1; h >= 0; --h) {
      final Polynomial<Z> up = h == 0 ? RING.zero() : mPaths.get(h - 1);
      final Polynomial<Z> weighted = RING.multiply(down.shift(mDegree.applyAsInt(h + 1)), Z.valueOf(mWeight.applyAsLong(h + 1)));
      down = mPaths.set(h, RING.add(up, weighted));
    }
  }

  /**
   * @return the next moment, starting at semilength zero
   */
  public Polynomial<Z> next() {
    final Polynomial<Z> row = mPaths.get(0);
    step();
    step();
    return row;
  }
}
