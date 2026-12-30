package irvine.oeis.a027;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A027845 Number of subgroups of index n in fundamental group of a certain fiber space.
 * @author Gregory Morse
 */
public class A027845 extends Sequence1 {

  private final int mEuler;
  private final A027840 mSurface;
  private final A027840 mDoubleCover;
  private final List<Z> mCounts = new ArrayList<>();
  private final List<Z> mOrientable = new ArrayList<>();

  private static A027840 surface(final int e) {
    return new A027840() {
      @Override
      protected int nu() {
        return e;
      }
    };
  }

  protected A027845(final int e) {
    mEuler = e;
    mSurface = surface(e);
    mDoubleCover = surface(2 * e);
  }

  /** Construct the sequence. */
  public A027845() {
    this(1);
  }

  @Override
  public Z next() {
    mCounts.add(mSurface.next());
    final int n = mCounts.size();
    // An orientable cover factors through the orientation double cover.
    mOrientable.add((n & 1) == 0 ? mDoubleCover.next() : Z.ZERO);
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int m = n / d.intValueExact();
      final Z orientable = mOrientable.get(m - 1);
      // Homomorphisms to Z/dZ: the nonorientable abelianization
      // replaces one free generator by a generator of order two.
      final Z other = mCounts.get(m - 1).subtract(orientable);
      sum = sum.add(orientable.multiply(d).add(other.multiply(d.isEven() ? 2 : 1)).multiply(d.pow((long) mEuler * m + 1)));
    }
    return sum;
  }
}
