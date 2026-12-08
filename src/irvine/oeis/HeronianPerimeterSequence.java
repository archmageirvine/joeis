package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.PrimitiveHeronianTable.Triangle;

/**
 * Perimeters and statistics of integer triangles with integer area.
 * @author Gregory Morse
 */
public class HeronianPerimeterSequence extends Sequence1 {

  /** Condition selecting triangles at a perimeter. */
  protected enum Selection {
    ALL, DISTINCT, ISOSCELES, SHORT_SQUAREFREE, MIDDLE_SQUAREFREE, LONG_SQUAREFREE, ALL_SQUAREFREE,
    SHORT_PRIME, MIDDLE_PRIME, LONG_PRIME, SCALED, SCALED_ONLY, SCALED_DISTINCT,
    SCALED_SHORT_SQUARE, SCALED_MIDDLE_SQUARE, SCALED_LONG_SQUARE
  }

  /** Statistic of the selected triangles. */
  protected enum Measure {
    PERIMETER, REPEATED_PERIMETER, COUNT, AREA_MAX, SHORT_MAX, MIDDLE_MAX, LONG_MAX, SHORT_SUM, MIDDLE_SUM,
    LONG_SUM, EVEN_SUM, EVEN_MAX, ODD_SUM, ODD_MAX, TRIANGLE_GAP_SUM
  }

  private final PrimitiveHeronianTable mTable = new PrimitiveHeronianTable();
  private final Map<Integer, List<Triangle>> mPrimitive = new HashMap<>();
  private final Fast mPrime = new Fast();
  private final Selection mSelection;
  private final Measure mMeasure;
  private int mS = 2;
  private int mRepeats = 0;

  /**
   * Construct the sequence.
   * @param selection triangle condition
   * @param measure statistic to emit
   */
  protected HeronianPerimeterSequence(final Selection selection, final Measure measure) {
    mSelection = selection;
    mMeasure = measure;
  }

  private static boolean square(final long value) {
    final long root = Functions.SQRT.l(value);
    return root * root == value;
  }

  private boolean matches(final Triangle t) {
    switch (mSelection) {
      case DISTINCT:
      case SCALED_DISTINCT:
        return t.distinct();
      case ISOSCELES:
        return !t.distinct();
      case SHORT_SQUAREFREE:
        return Predicates.SQUARE_FREE.is(t.mA);
      case MIDDLE_SQUAREFREE:
        return Predicates.SQUARE_FREE.is(t.mB);
      case LONG_SQUAREFREE:
        return Predicates.SQUARE_FREE.is(t.mC);
      case ALL_SQUAREFREE:
        return Predicates.SQUARE_FREE.is(t.mA) && Predicates.SQUARE_FREE.is(t.mB) && Predicates.SQUARE_FREE.is(t.mC);
      case SHORT_PRIME:
        return mPrime.isPrime(t.mA);
      case MIDDLE_PRIME:
        return mPrime.isPrime(t.mB);
      case LONG_PRIME:
        return mPrime.isPrime(t.mC);
      case SCALED_SHORT_SQUARE:
        return square(t.mA);
      case SCALED_MIDDLE_SQUARE:
        return square(t.mB);
      case SCALED_LONG_SQUARE:
        return square(t.mC);
      default:
        return true;
    }
  }

  private void includeScaled(final List<Triangle> triangles, final int reduced) {
    if (reduced < mS) {
      final int mult = mS / reduced;
      for (final Triangle t : mPrimitive.computeIfAbsent(reduced, mTable::at)) {
        final Triangle scaled = t.scaled(mult);
        if (matches(scaled)) {
          triangles.add(scaled);
        }
      }
    }
  }

  private List<Triangle> find() {
    if (mSelection.ordinal() < Selection.SCALED.ordinal()) {
      final List<Triangle> triangles = mTable.at(mS);
      if (mSelection == Selection.ALL) {
        return triangles;
      }
      final List<Triangle> chosen = new ArrayList<>();
      for (final Triangle t : triangles) {
        if (matches(t)) {
          chosen.add(t);
        }
      }
      return chosen;
    }
    if (mSelection == Selection.SCALED_ONLY && !mPrimitive.computeIfAbsent(mS, mTable::at).isEmpty()) {
      return List.of();
    }
    final List<Triangle> triangles = new ArrayList<>();
    for (int d = 2; d <= mS / d; ++d) {
      if (mS % d == 0) {
        includeScaled(triangles, d);
        if (d != mS / d) {
          includeScaled(triangles, mS / d);
        }
      }
    }
    return triangles;
  }

  private static long parity(final Triangle t, final int parity, final boolean max) {
    final long a = (t.mA & 1) == parity ? t.mA : 0;
    final long b = (t.mB & 1) == parity ? t.mB : 0;
    final long c = (t.mC & 1) == parity ? t.mC : 0;
    return max ? Math.max(a, Math.max(b, c)) : a + b + c;
  }

  private Z statistic(final List<Triangle> triangles) {
    if (mMeasure == Measure.COUNT) {
      return Z.valueOf(triangles.size());
    }
    Z result = Z.ZERO;
    for (final Triangle t : triangles) {
      switch (mMeasure) {
        case AREA_MAX:
          result = result.max(Z.valueOf(t.mArea));
          break;
        case SHORT_MAX:
          result = result.max(Z.valueOf(t.mA));
          break;
        case MIDDLE_MAX:
          result = result.max(Z.valueOf(t.mB));
          break;
        case LONG_MAX:
          result = result.max(Z.valueOf(t.mC));
          break;
        case SHORT_SUM:
          result = result.add(t.mA);
          break;
        case MIDDLE_SUM:
          result = result.add(t.mB);
          break;
        case LONG_SUM:
          result = result.add(t.mC);
          break;
        case EVEN_SUM:
          result = result.add(parity(t, 0, false));
          break;
        case ODD_SUM:
          result = result.add(parity(t, 1, false));
          break;
        case EVEN_MAX:
          result = result.max(Z.valueOf(parity(t, 0, true)));
          break;
        case ODD_MAX:
          result = result.max(Z.valueOf(parity(t, 1, true)));
          break;
        default:
          result = result.add(t.mA + t.mB - t.mC);
          break;
      }
    }
    return result;
  }

  @Override
  public Z next() {
    if (mRepeats > 0) {
      --mRepeats;
      return Z.valueOf(2L * mS);
    }
    while (true) {
      mS = Math.incrementExact(mS);
      final List<Triangle> triangles = find();
      if (!triangles.isEmpty()) {
        if (mMeasure == Measure.REPEATED_PERIMETER) {
          mRepeats = triangles.size() - 1;
          return Z.valueOf(2L * mS);
        }
        return mMeasure == Measure.PERIMETER ? Z.valueOf(2L * mS) : statistic(triangles);
      }
    }
  }
}
