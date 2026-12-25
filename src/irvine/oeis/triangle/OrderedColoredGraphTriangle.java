package irvine.oeis.triangle;

import irvine.math.MemoryFunction1;
import irvine.math.MemoryFunctionInt2;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Edge or descent distributions for graphs with ordered independent color classes.
 * @author Gregory Morse
 */
public class OrderedColoredGraphTriangle extends BaseTriangle {

  /** Rules for the number of colors and for the counted edges. */
  public enum Mode {
    /** Two available colors, counted by descents. */
    TWO,
    /** Two available colors and no descents; count edges. */
    ASCENTS,
    /** Sum over all numbers of nonempty classes, counted by descents. */
    ALL,
    /** Use a separate color for every vertex, counted by descents. */
    DISTINCT
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> ONE_PLUS_X = Polynomial.create(1, 1);
  private final Mode mMode;
  private final MemoryFunctionInt2<Polynomial<Z>> mShuffles = new MemoryFunctionInt2<>() {
    @Override
    protected Polynomial<Z> compute(final int a, final int b) {
      if (a == 0 || b == 0) {
        return RING.one();
      }
      // The largest label is either in the lower class (giving b possible
      // descents) or in the upper class (giving a possible ascents).
      if (mMode == Mode.ASCENTS) {
        return RING.add(get(a - 1, b), RING.multiply(get(a, b - 1), RING.pow(ONE_PLUS_X, a)));
      }
      return RING.add(RING.multiply(get(a - 1, b), RING.pow(ONE_PLUS_X, b)),
        RING.multiply(get(a, b - 1), Z.ONE.shiftLeft(a)));
    }
  };

  private final MemoryFunction1<Polynomial<Z>> mRows = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      if (n == 0) {
        return RING.one();
      }
      Polynomial<Z> sum = RING.zero();
      if (mMode == Mode.TWO || mMode == Mode.ASCENTS) {
        for (int a = 0; a <= n; ++a) {
          sum = RING.add(sum, mShuffles.get(a, n - a));
        }
      } else {
        final int max = mMode == Mode.DISTINCT ? 1 : n;
        for (int b = 1; b <= max; ++b) {
          sum = RING.add(sum, RING.multiply(get(n - b), mShuffles.get(n - b, b)));
        }
      }
      return sum;
    }
  };

  /**
   * Choose a coloring convention.
   * @param mode counting convention
   */
  protected OrderedColoredGraphTriangle(final Mode mode) {
    super(0, 0, 0, n -> (mode == Mode.TWO || mode == Mode.ASCENTS ? n * n / 4 : n * (n - 1) / 2) + 1);
    mMode = mode;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mRows.get(n).coeff(k);
  }
}
