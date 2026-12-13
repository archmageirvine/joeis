package irvine.oeis.a321;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A321781 Least q &gt; 1 letting Josephus survive if he finds himself at position j in the circle of m persons, but is allowed to name the elimination parameter q such that every q-th person is executed, written as triangle T(m,j), m &gt; 1, j &lt;= m.
 * @author Gregory Morse
 */
public class A321781 extends Triangle {

  /** Construct the sequence. */
  public A321781() {
    super(1);
  }

  private int mSize = 0;
  private Z[] mSteps;

  /**
   * Return the least step giving each survivor position.
   * @param n number of people
   * @param minimum the least eligible step
   * @return steps, indexed by zero-based survivor position
   */
  public static Z[] minimumSteps(final int n, final int minimum) {
    final Z[] counts = new Z[n];
    int remaining = n;
    for (Z q = Z.valueOf(minimum); remaining > 0; q = q.add(1)) {
      final int j = Josephus.survivor(n, q) - 1;
      if (counts[j] == null) {
        counts[j] = q;
        --remaining;
      }
    }
    return counts;
  }

  /**
   * Return the index of the largest minimum.
   * @param steps minimum step for each survivor
   * @return the zero-based index
   */
  public static int recordPosition(final Z[] steps) {
    int pos = 0;
    for (int i = 1; i < steps.length; ++i) {
      if (steps[i].compareTo(steps[pos]) > 0) {
        pos = i;
      }
    }
    return pos;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ZERO;
    }
    if (mSize != n + 1) {
      mSize = n + 1;
      mSteps = minimumSteps(mSize, 2);
    }
    return mSteps[k];
  }
}
