package irvine.oeis.a241;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.a173.A173018;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A241719 Number T(n,k) of compositions of n into distinct parts with exactly k descents; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(floor((sqrt(1+8*n)-3)/2),0), read by rows.
 * @author Gregory Morse
 */
public class A241719 extends BaseTriangle {

  private final DistinctCompositionCounts mCounts = new DistinctCompositionCounts();
  private final A173018 mEulerian = new A173018();

  /** Construct the triangle. */
  public A241719() {
    super(0, 0, 0, n -> (int) Math.max(1, DistinctCompositionCounts.maxLength(n)));
  }

  /**
   * Make a column by the number of descents.
   * @param descents number of descents
   * @return function of the total
   */
  public Function<Long, Z> column(final long descents) {
    return mCounts.byLength(k -> mEulerian.get(Math.toIntExact(k), Math.toIntExact(descents)));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.weighted((total, length) -> mEulerian.get(Math.toIntExact(length), k)).apply((long) n);
  }
}
