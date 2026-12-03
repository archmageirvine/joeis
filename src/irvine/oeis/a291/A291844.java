package irvine.oeis.a291;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A291844 Triangle T(n,k) read by rows: coefficients of polynomials P_n(t) defined in Formula section.
 * @author Gregory Morse
 */
public class A291844 extends BaseTriangle {

  private final ChordDiagramSeries mSeries = new ChordDiagramSeries(Integer.MAX_VALUE);

  /** Construct the sequence. */
  public A291844() {
    super(0, 0, 0, n -> Math.max(1, (int) ((2L * n + 2) / 3)));
  }

  @Override
  protected Z compute(final int n, final int k) {
    return triangleElement(n, k);
  }

  @Override
  public Z get(final int n, final int k) {
    return triangleElement(n, k);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return n < 0 || k < 0 || k >= mSizeFct.apply(n) ? Z.ZERO : mSeries.derivedCoefficient(n, k);
  }

  /**
   * Extract a column using only the necessary powers of the loop weight.
   * @param k column
   * @return the indexed column
   */
  public static Function<Long, Z> column(final int k) {
    final ChordDiagramSeries series = new ChordDiagramSeries(k);
    return n -> series.derivedCoefficient(Math.toIntExact(n), k);
  }

  /**
   * Evaluate each row's polynomial at the given loop weight.
   * @param t loop weight
   * @return the indexed values
   */
  public static Function<Long, Z> specialize(final Z t) {
    final ChordDiagramSeries series = new ChordDiagramSeries(t);
    return n -> series.derivedCoefficient(Math.toIntExact(n), 0);
  }
}
