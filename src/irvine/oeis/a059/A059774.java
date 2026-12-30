package irvine.oeis.a059;

import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A059774 Consider the line segment in R^n from the origin to the point P=(1,2,3,...,n); let d = squared distance to this line from the closest point of Z^n (excluding the endpoints). Sequence gives d times P.P.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A059774 extends Sequence2 {

  private int mN = 1;

  /** Positive coordinates in increasing order. */
  protected int coordinate(final int k) {
    return k;
  }

  private static final class Crossing implements Comparable<Crossing> {
    private final int mValue;
    private long mOdd = 1;

    private Crossing(final int value) {
      mValue = value;
    }

    @Override
    public int compareTo(final Crossing other) {
      return Long.compare(mOdd * other.mValue, other.mOdd * mValue);
    }
  }

  @Override
  public Z next() {
    ++mN;
    final PriorityQueue<Crossing> queue = new PriorityQueue<>();
    Z norm = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      final int x = coordinate(k);
      norm = norm.add((long) x * x);
      queue.add(new Crossing(x));
    }
    // Sweep t from 0 to 1/2 by reflection. The nearest lattice point q
    // to t*v changes when a coordinate crosses a half-integer. Before
    // the first crossing the best nonzero candidate is the last unit vector.
    Z dot = Z.ZERO;
    Z square = Z.ZERO;
    Z best = norm;
    while (!queue.isEmpty()) {
      final Crossing e = queue.remove();
      dot = dot.add(e.mValue);
      square = square.add(e.mOdd);
      // Scaled squared distance from q to the line through v.
      best = best.min(norm.multiply(square).subtract(dot.square()));
      e.mOdd += 2;
      if (e.mOdd <= e.mValue) {
        queue.add(e);
      }
    }
    return best;
  }
}
