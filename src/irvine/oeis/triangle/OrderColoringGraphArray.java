package irvine.oeis.triangle;

import irvine.math.MemoryFunction1;
import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Graphs or digraphs with ordered colors, by vertex count and number of colors.
 * @author Gregory Morse
 */
public class OrderColoringGraphArray extends AntidiagonalSequence {

  /** Rules for orientation, color order and edges within one color. */
  public enum Mode {
    /** Colors are weakly increasing with labels, and edges join unequal colors. */
    MONOTONE,
    /** Orient edges acyclically and allow arcs between equal colors. */
    ACYCLIC,
    /** An arc must strictly increase both label and color. */
    STRICT,
    /** An arc must increase label and weakly increase color. */
    WEAK
  }

  private static final class Counts extends MemoryFunctionInt2<Z> {
    private final Mode mMode;
    private final MemoryFunction1<Z> mDag = new MemoryFunction1<>() {
      @Override
      protected Z compute(final int n) {
        if (n == 0) {
          return Z.ONE;
        }
        Z sum = Z.ZERO;
        for (int j = 1; j <= n; ++j) {
          final Z term = Binomial.binomial(n, j).multiply(get(n - j)).shiftLeft((long) j * (n - j));
          sum = sum.signedAdd((j & 1) == 1, term);
        }
        return sum;
      }
    };

    Counts(final Mode mode) {
      mMode = mode;
    }

    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return Z.ONE;
      }
      if (k == 0) {
        return Z.ZERO;
      }
      Z sum = Z.ZERO;
      for (int j = 0; j <= n; ++j) {
        final Z rest = get(n - j, k - 1);
        final Z factor;
        switch (mMode) {
          case MONOTONE:
            factor = Z.ONE.shiftLeft((long) j * (n - j));
            break;
          case ACYCLIC:
            factor = Binomial.binomial(n, j).multiply(mDag.get(j)).shiftLeft((long) j * (n - j));
            break;
          case STRICT:
            factor = Binomial.gaussianBinomial(n, j, 2);
            break;
          default:
            factor = Binomial.gaussianBinomial(n, j, 2).shiftLeft((long) j * (j - 1) / 2);
            break;
        }
        sum = sum.add(factor.multiply(rest));
      }
      return sum;
    }
  }

  /**
   * Choose the counting and reading conventions.
   * @param mode orientation and color convention
   * @param transpose whether vertices decrease along each antidiagonal
   */
  protected OrderColoringGraphArray(final Mode mode, final boolean transpose) {
    super(new MemoryFunctionInt2<>() {
      private final Counts mCounts = new Counts(mode);

      @Override
      protected Z compute(final int n, final int k) {
        return transpose ? mCounts.get(k, n) : mCounts.get(n, k);
      }
    });
  }
}
