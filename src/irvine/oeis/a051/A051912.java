package irvine.oeis.a051;

import java.util.ArrayList;
import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A051912 a(n) is the smallest integer such that the sum of any three ordered terms a(k), k &lt;= n, is unique.
 * @author Sean A. Irvine
 */
public class A051912 extends CachedSequence {

  private final ArrayList<Z> mPairs = new ArrayList<>();
  private final HashSet<Z> mTriples = new HashSet<>();

  protected A051912(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A051912() {
    this(0);
  }

  protected Z successor(final Z n) {
    return n.add(1);
  }

  private boolean isOk(final Z n, final int index) {
    final Z twice = n.multiply2();
    for (int k = getOffset(); k < index; ++k) {
      if (mTriples.contains(twice.add(a(k)))) {
        return false;
      }
    }
    for (final Z pair : mPairs) {
      if (mTriples.contains(n.add(pair))) {
        return false;
      }
    }
    return true;
  }

  @Override
  protected Z compute(final Z index) {
    final int i = index.intValueExact();
    while (values().size() < i - getOffset()) {
      a(getOffset() + values().size());
    }
    Z n = i == getOffset() ? Z.NEG_ONE : a(i - 1);
    do {
      n = successor(n);
    } while (!isOk(n, i));
    for (int k = getOffset(); k < i; ++k) {
      mPairs.add(n.add(a(k)));
    }
    mPairs.add(n.multiply2());
    for (final Z pair : mPairs) {
      mTriples.add(n.add(pair));
    }
    return n;
  }
}
