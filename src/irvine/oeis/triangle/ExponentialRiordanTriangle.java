package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * An exponential Riordan or almost-Riordan array.
 * @author Gregory Morse
 */
public class ExponentialRiordanTriangle extends LambdaTriangle {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;

  private static BiFunction<Integer, Integer, Z> columns(final String g, final String f, final String first) {
    final List<Series<Q>> columns = new ArrayList<>();
    columns.add(SeriesParser.parse(g));
    final Series<Q> factor = SeriesParser.parse(f);
    final Series<Q> special = first == null ? null : SeriesParser.parse(first);
    return (n, k) -> {
      if (special != null && k == 0) {
        return special.coeff(n).multiply(Functions.FACTORIAL.z(n)).toZ();
      }
      final int shift = special == null ? 0 : 1;
      final int col = k - shift;
      final int row = n - shift;
      while (columns.size() <= col) {
        columns.add(RING.multiply(columns.get(columns.size() - 1), factor));
      }
      return columns.get(col).coeff(row).multiply(Functions.FACTORIAL.z(row)).divide(Functions.FACTORIAL.z(col)).toZ();
    };
  }

  /**
   * Construct the exponential array whose column k has generating function G(x)*F(x)^k/k!.
   * @param offset sequence offset
   * @param g G(x)
   * @param f F(x)
   */
  protected ExponentialRiordanTriangle(final int offset, final String g, final String f) {
    super(offset, columns(g, f, null));
  }

  /**
   * Construct the array starting at a specified principal corner.
   * @param offset sequence offset
   * @param corner first row and column
   * @param g G(x)
   * @param f F(x)
   */
  protected ExponentialRiordanTriangle(final int offset, final int corner, final String g, final String f) {
    super(offset, corner, corner, columns(g, f, null));
  }

  /**
   * Construct the almost-Riordan array with a separate column zero.
   * @param offset sequence offset
   * @param first exponential generating function of column zero
   * @param g generating function of the inner array's column zero
   * @param f series raised to column powers in the inner array
   */
  protected ExponentialRiordanTriangle(final int offset, final String first, final String g, final String f) {
    super(offset, columns(g, f, first));
  }
}
